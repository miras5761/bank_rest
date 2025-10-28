package com.example.bankcards.controller;

import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardCreateResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.exception.CardAlreadyExistException;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/card")
@RequiredArgsConstructor
public class AdminCardController {

    private final CardService cardService;

    @PostMapping("/createCard")
    public ResponseEntity<?> createCard(
            @RequestBody CardCreateRequest request)
    {
        try {
            CardCreateResponse response = cardService.createCard(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (CardAlreadyExistException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/getCard/{cardId}")
    public ResponseEntity<?> getCard(@PathVariable Integer cardId) {
        try {
            CardGetResponse response = cardService.getCardById(cardId);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (CardNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping()
    public ResponseEntity<?> getAllCards() {
        try {
            List<CardGetResponse> result = cardService.getAllCards();
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (CardNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/activateCard/{cardId}")
    public ResponseEntity<?> activateCard(
            @PathVariable Integer cardId) {
        try {
            CardUpdateDto result = cardService.activateCard(cardId);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (CardNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/blockCard/{cardId}")
    public ResponseEntity<?> blockCard(
            @PathVariable Integer cardId) {
        try {
            CardUpdateDto result = cardService.blockCard(cardId);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (CardNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("deleteCard/{cardId}")
    public ResponseEntity<?> deleteCard(@PathVariable Integer cardId) {
        try {
            cardService.deleteCard(cardId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (CardNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
