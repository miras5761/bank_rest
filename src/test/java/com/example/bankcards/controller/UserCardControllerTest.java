package com.example.bankcards.controller;

import com.example.bankcards.dto.CardGetBalanceResponse;
import com.example.bankcards.dto.CardGetResponse;
import com.example.bankcards.exception.CardAccessDeniedException;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.exception.InsufficientFundsException;
import com.example.bankcards.exception.UserNotFoundException;
import com.example.bankcards.service.CardService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.security.Principal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserCardControllerTest {

    @Mock
    private CardService cardService;

    @InjectMocks
    private UserCardController userCardController;

    @Mock
    private Principal principal;

    private CardGetResponse cardResponse1;
    private CardGetBalanceResponse balanceResponse;

    @BeforeEach
    void setUp() {
        cardResponse1 = new CardGetResponse();
        cardResponse1.setCardNumber("**** **** **** 1234");
        cardResponse1.setOwner("Miras Ospan");

        balanceResponse = new CardGetBalanceResponse();
        balanceResponse.setCardNumber("**** **** **** 1234");
        balanceResponse.setOwner("Miras Ospan");
        balanceResponse.setBalance(1000.0);
    }

    @Test
    void testGetCards_Success() {
        List<CardGetResponse> cards = Arrays.asList(cardResponse1);
        when(cardService.getAllCardsByUserId(principal)).thenReturn(cards);

        ResponseEntity<?> response = userCardController.getCards(principal);

        assertEquals(HttpStatus.FOUND, response.getStatusCode());
        assertEquals(cards, response.getBody());
        verify(cardService, times(1)).getAllCardsByUserId(principal);
    }

    @Test
    void testGetCards_UserNotFound() {
        when(cardService.getAllCardsByUserId(principal)).thenThrow(new UserNotFoundException("User not found"));

        ResponseEntity<?> response = userCardController.getCards(principal);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("User not found", response.getBody());
    }

    @Test
    void testGetBalance_Success() {
        when(cardService.getBalance(1, principal)).thenReturn(balanceResponse);

        ResponseEntity<?> response = userCardController.getBalance(1, principal);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(balanceResponse, response.getBody());
        verify(cardService, times(1)).getBalance(1, principal);
    }

    @Test
    void testGetBalance_CardNotFound() {
        when(cardService.getBalance(1, principal)).thenThrow(new CardNotFoundException("Card not found"));

        ResponseEntity<?> response = userCardController.getBalance(1, principal);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Card not found", response.getBody());
    }

    @Test
    void testGetBalance_AccessDenied() {
        when(cardService.getBalance(1, principal)).thenThrow(new CardAccessDeniedException("Access denied"));

        ResponseEntity<?> response = userCardController.getBalance(1, principal);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Access denied", response.getBody());
    }

    @Test
    void testRequestBlockCard_Success() {
        doNothing().when(cardService).requestBlock(1, principal);

        ResponseEntity<?> response = userCardController.requestBlockCard(1, principal);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(cardService, times(1)).requestBlock(1, principal);
    }

    @Test
    void testRequestBlockCard_AccessDenied() {
        doThrow(new CardAccessDeniedException("Access denied")).when(cardService).requestBlock(1, principal);

        ResponseEntity<?> response = userCardController.requestBlockCard(1, principal);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Access denied", response.getBody());
    }

    @Test
    void testTransfer_Success() {
        doNothing().when(cardService).transfer(500.0, 1, 2, principal);

        ResponseEntity<String> response = userCardController.transfer(500.0, 1, 2, principal);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Funds transferred successfully", response.getBody());
        verify(cardService, times(1)).transfer(500.0, 1, 2, principal);
    }

    @Test
    void testTransfer_InsufficientFunds() {
        doThrow(new InsufficientFundsException("Insufficient funds")).when(cardService)
                .transfer(500.0, 1, 2, principal);

        ResponseEntity<String> response = userCardController.transfer(500.0, 1, 2, principal);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Insufficient funds", response.getBody());
    }

    @Test
    void testTransfer_AccessDenied() {
        doThrow(new CardAccessDeniedException("Access denied")).when(cardService)
                .transfer(500.0, 1, 2, principal);

        ResponseEntity<String> response = userCardController.transfer(500.0, 1, 2, principal);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Access denied", response.getBody());
    }
}
