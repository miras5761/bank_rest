package com.example.bankcards.exception;

public class CardAccessDeniedException extends RuntimeException {
    public CardAccessDeniedException() {
        super("You are not allowed to access this card");
    }

    public CardAccessDeniedException(String message) {
        super(message);
    }
}