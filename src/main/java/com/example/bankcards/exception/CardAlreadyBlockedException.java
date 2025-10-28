package com.example.bankcards.exception;

public class CardAlreadyBlockedException extends RuntimeException{

    public CardAlreadyBlockedException() {
        super("Card is already blocked");
    }

    public CardAlreadyBlockedException(String message) {
        super(message);
    }
}
