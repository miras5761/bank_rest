package com.example.bankcards.service;

import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardCreateResponse;
import com.example.bankcards.dto.CardGetBalanceResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.Role;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.CardAccessDeniedException;
import com.example.bankcards.exception.CardAlreadyActiveException;
import com.example.bankcards.exception.CardAlreadyBlockedException;
import com.example.bankcards.exception.CardAlreadyExistException;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.exception.InsufficientFundsException;
import com.example.bankcards.exception.UserNotFoundException;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final UserRepository userRepository;
    private final CardMapper cardMapper;

    public CardCreateResponse createCard(CardCreateRequest request) {
        Card card = cardRepository.findByCardNumber(request.getCardNumber());
        if (card != null) {
            throw new CardAlreadyExistException();
        }

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(UserNotFoundException::new);
        Card newCard = Card.builder()
                .cardNumber(request.getCardNumber())
                .owner(request.getOwner())
                .cardStatus(CardStatus.ACTIVE)
                .validityPeriod(Date.from(
                        LocalDateTime.now()
                                .plusYears(3)
                                .plusMonths(1)
                                .withDayOfMonth(LocalDate.now().plusMonths(1).lengthOfMonth())
                                .atZone(ZoneId.systemDefault())
                                .toInstant()))
                .balance(0)
                .user(user)
                .build();

        cardRepository.save(newCard);
        return cardMapper.toResponse(newCard);
    }

    public CardGetResponse getCardById(Integer cardId) {
        Card card = getCard(cardId);
        return cardMapper.toGetResponse(card);
    }

    public List<CardGetResponse> getAllCards() {
        return cardRepository.findAll().stream()
                .map(cardMapper::toGetResponse).toList();
    }

    public CardUpdateDto activateCard(Integer cardId) {
        Card card = getCard(cardId);
        if (card.getCardStatus().equals(CardStatus.ACTIVE)) {
            throw new CardAlreadyActiveException();
        } else {
            card.setCardStatus(CardStatus.ACTIVE);
            cardRepository.save(card);
        }
        return cardMapper.toUpdateResponse(card);
    }

    public CardUpdateDto blockCard(Integer cardId) {
        Card card = getCard(cardId);
        if (card.getCardStatus().equals(CardStatus.BLOCKED)) {
            throw new CardAlreadyBlockedException();
        } else {
            card.setCardStatus(CardStatus.BLOCKED);
            cardRepository.save(card);
        }
        return cardMapper.toUpdateResponse(card);
    }


    public void deleteCard(Integer cardId) {
        Card card = getCard(cardId);
        cardRepository.delete(card);
    }

    private Card getCard(Integer cardId) {
        return cardRepository.findById(cardId)
                .orElseThrow(CardNotFoundException::new);
    }

    public List<CardGetResponse> getAllCardsByUserId(Principal principal) {
        String email = principal.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("This user does not have cards!"));
        return cardRepository.findAllByUser(user)
                .stream()
                .map(cardMapper::toGetResponse)
                .toList();
    }

    public CardGetBalanceResponse getBalance(Integer cardId, Principal principal) {
        User user = getCurrentUser(principal);
        Card card = getCard(cardId);
        if (user.getId().equals(card.getUser().getId())) {
            return cardMapper.toGetBalanceResponse(card);
        } else if (user.getRole().equals(Role.ADMIN)) {// хотя наверно даже админ не может смотреть баланс :)
            return cardMapper.toGetBalanceResponse(card);
        } else {
            throw new CardAccessDeniedException();
        }
    }

    public void requestBlock(Integer cardId, Principal principal) {
        User user = getCurrentUser(principal);
        Card card = getCard(cardId);
        if (user.getCards().contains(card)) {
            blockCard(cardId);
        } else {
            throw new CardAccessDeniedException();
        }
    }

    @Transactional
    public void transfer(Double amount, Integer fromCardId, Integer toCardId, Principal principal) {
        User user = getCurrentUser(principal);
        Card fromCard = getCard(fromCardId);
        Card toCard = getCard(toCardId);
        if (user.getCards().contains(fromCard) && user.getCards().contains(toCard)) {
            if (fromCard.getBalance() >= amount) {
                toCard.setBalance(toCard.getBalance() + amount);
                fromCard.setBalance(fromCard.getBalance() - amount);
                cardRepository.save(fromCard);
                cardRepository.save(toCard);
            } else {
                throw new InsufficientFundsException();
            }
        } else {
            throw new CardAccessDeniedException("You can transfer funds only between your cards!");
        }
    }

    private User getCurrentUser(Principal principal) {
        String email = principal.getName();
        return userRepository.findByEmail(email)
                .orElseThrow(UserNotFoundException::new);
    }
}
