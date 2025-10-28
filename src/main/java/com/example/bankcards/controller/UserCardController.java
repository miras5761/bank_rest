package com.example.bankcards.controller;

import com.example.bankcards.dto.CardGetBalanceResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.exception.CardAccessDeniedException;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.exception.InsufficientFundsException;
import com.example.bankcards.exception.UserNotFoundException;
import com.example.bankcards.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class UserCardController {

    private final CardService cardService;

    @GetMapping
    public ResponseEntity<?> getCards(Principal principal) {
        try {
            List<CardGetResponse> result = cardService.getAllCardsByUserId(principal);
            return new ResponseEntity<>(result, HttpStatus.FOUND);
        } catch (UserNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("{cardId}/balance")
    public ResponseEntity<?> getBalance(
            @PathVariable Integer cardId,
            Principal principal) {
        try {
            CardGetBalanceResponse result = cardService.getBalance(cardId, principal);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (CardNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (CardAccessDeniedException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/blockCard/{cardId}")
    public ResponseEntity<?> requestBlockCard(
            @PathVariable Integer cardId,
            Principal principal
    ) {
        try {
            cardService.requestBlock(cardId, principal);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (CardAccessDeniedException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/transfer/{fromCardId}/{toCardId}")
    public ResponseEntity<String> transfer(
            @RequestParam Double amount,
            @PathVariable Integer fromCardId,
            @PathVariable Integer toCardId,
            Principal principal
    ) {
        try {
            cardService.transfer(amount, fromCardId, toCardId, principal);
            String message = "Funds transferred successfully";
            return new ResponseEntity<>(message, HttpStatus.OK);
        } catch (InsufficientFundsException | CardAccessDeniedException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
