package com.example.bankcards.controller;

import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardCreateResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.dto.CardUpdateDto;
import com.example.bankcards.exception.CardAlreadyExistException;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.service.CardService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class AdminCardControllerTest {

    @Mock
    private CardService cardService;

    @InjectMocks
    private AdminCardController adminCardController;

    @Test
    void testCreateCard_success() throws CardAlreadyExistException {
        CardCreateRequest request = new CardCreateRequest();
        request.setCardNumber("1234123412341234");
        request.setOwner("Miras Ospan");
        request.setUserId(1);

        CardCreateResponse response = new CardCreateResponse();
        response.setCardNumber("1234123412341234");
        response.setOwner("Miras Ospan");

        when(cardService.createCard(request)).thenReturn(response);

        ResponseEntity<?> result = adminCardController.createCard(request);

        assertEquals(HttpStatus.CREATED, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void testCreateCard_alreadyExist() throws CardAlreadyExistException {
        CardCreateRequest request = new CardCreateRequest();
        when(cardService.createCard(request)).thenThrow(new CardAlreadyExistException("Card exists"));

        ResponseEntity<?> result = adminCardController.createCard(request);

        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertEquals("Card exists", result.getBody());
    }

    @Test
    void testGetCard_success() throws CardNotFoundException {
        CardGetResponse response = new CardGetResponse();
        response.setCardNumber("1234123412341234");
        when(cardService.getCardById(1)).thenReturn(response);

        ResponseEntity<?> result = adminCardController.getCard(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(response, result.getBody());
    }

    @Test
    void testGetCard_notFound() throws CardNotFoundException {
        when(cardService.getCardById(1)).thenThrow(new CardNotFoundException("Not found"));

        ResponseEntity<?> result = adminCardController.getCard(1);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Not found", result.getBody());
    }

    @Test
    void testGetAllCards_success() throws CardNotFoundException {
        CardGetResponse card1 = new CardGetResponse();
        CardGetResponse card2 = new CardGetResponse();
        List<CardGetResponse> cards = List.of(card1, card2);

        when(cardService.getAllCards()).thenReturn(cards);

        ResponseEntity<?> result = adminCardController.getAllCards();

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(cards, result.getBody());
    }

    @Test
    void testActivateCard_success() throws CardNotFoundException {
        CardUpdateDto updateDto = new CardUpdateDto();
        when(cardService.activateCard(1)).thenReturn(updateDto);

        ResponseEntity<?> result = adminCardController.activateCard(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(updateDto, result.getBody());
    }

    @Test
    void testBlockCard_success() throws CardNotFoundException {
        CardUpdateDto updateDto = new CardUpdateDto();
        when(cardService.blockCard(1)).thenReturn(updateDto);

        ResponseEntity<?> result = adminCardController.blockCard(1);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(updateDto, result.getBody());
    }

    @Test
    void testDeleteCard_success() throws CardNotFoundException {
        ResponseEntity<?> result = adminCardController.deleteCard(1);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(cardService).deleteCard(1);
    }

    @Test
    void testDeleteCard_notFound() throws CardNotFoundException {
        doThrow(new CardNotFoundException("Not found")).when(cardService).deleteCard(1);

        ResponseEntity<?> result = adminCardController.deleteCard(1);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
        assertEquals("Not found", result.getBody());
    }
}
