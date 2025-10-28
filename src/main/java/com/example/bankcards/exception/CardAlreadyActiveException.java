package com.example.bankcards.exception;

public class CardAlreadyActiveException extends RuntimeException{

    public CardAlreadyActiveException() {
        super("Card is already active");
    }

    public CardAlreadyActiveException(String message) {
        super(message);
    }
}
