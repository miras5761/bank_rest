package com.example.bankcards.service;

import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardCreateResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.entity.Card;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.CardAlreadyExistException;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.exception.InsufficientFundsException;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {

    @Mock
    private CardRepository cardRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private CardMapper cardMapper;

    @InjectMocks
    private CardService cardService;

    @Mock
    private Principal principal;

    @Test
    void createCard_Success() {
        CardCreateRequest request = new CardCreateRequest();
        request.setCardNumber("1234567812345678");
        request.setOwner("Miras Ospan");
        request.setUserId(1);

        User user = new User();
        user.setId(1);

        when(cardRepository.findByCardNumber(request.getCardNumber())).thenReturn(null);
        when(userRepository.findById(1)).thenReturn(Optional.of(user));

        Card newCard = new Card();
        newCard.setCardNumber(request.getCardNumber());
        newCard.setOwner(request.getOwner());
        newCard.setUser(user);
        when(cardMapper.toResponse(any(Card.class))).thenReturn(new CardCreateResponse());

        CardCreateResponse response = cardService.createCard(request);

        assertNotNull(response);
        verify(cardRepository, times(1)).save(any(Card.class));
        verify(cardMapper, times(1)).toResponse(any(Card.class));
    }

    @Test
    void createCard_AlreadyExists() {
        CardCreateRequest request = new CardCreateRequest();
        request.setCardNumber("1234");

        when(cardRepository.findByCardNumber("1234")).thenReturn(new Card());

        assertThrows(CardAlreadyExistException.class, () -> cardService.createCard(request));
    }

    @Test
    void getCardById_Success() {
        Card card = new Card();
        card.setId(1);
        CardGetResponse response = new CardGetResponse();
        when(cardRepository.findById(1)).thenReturn(Optional.of(card));
        when(cardMapper.toGetResponse(card)).thenReturn(response);

        CardGetResponse result = cardService.getCardById(1);

        assertEquals(response, result);
    }

    @Test
    void getCardById_NotFound() {
        when(cardRepository.findById(1)).thenReturn(Optional.empty());
        assertThrows(CardNotFoundException.class, () -> cardService.getCardById(1));
    }

    @Test
    void transfer_Success() {
        User user = new User();
        user.setId(1);
        Card fromCard = new Card();
        fromCard.setId(1);
        fromCard.setBalance(1000.0);
        fromCard.setUser(user);

        Card toCard = new Card();
        toCard.setId(2);
        toCard.setBalance(500.0);
        toCard.setUser(user);

        user.setCards(List.of(fromCard, toCard));

        when(principal.getName()).thenReturn("email");
        when(userRepository.findByEmail("email")).thenReturn(Optional.of(user));
        when(cardRepository.findById(1)).thenReturn(Optional.of(fromCard));
        when(cardRepository.findById(2)).thenReturn(Optional.of(toCard));

        cardService.transfer(200.0, 1, 2, principal);

        assertEquals(800.0, fromCard.getBalance());
        assertEquals(700.0, toCard.getBalance());
        verify(cardRepository).save(fromCard);
        verify(cardRepository).save(toCard);
    }

    @Test
    void transfer_InsufficientFunds() {
        User user = new User();
        user.setId(1);
        Card fromCard = new Card();
        fromCard.setId(1);
        fromCard.setBalance(100.0);
        fromCard.setUser(user);

        Card toCard = new Card();
        toCard.setId(2);
        toCard.setBalance(500.0);
        toCard.setUser(user);

        user.setCards(List.of(fromCard, toCard));

        when(principal.getName()).thenReturn("email");
        when(userRepository.findByEmail("email")).thenReturn(Optional.of(user));
        when(cardRepository.findById(1)).thenReturn(Optional.of(fromCard));
        when(cardRepository.findById(2)).thenReturn(Optional.of(toCard));

        assertThrows(InsufficientFundsException.class,
                () -> cardService.transfer(200.0, 1, 2, principal));
    }
}
