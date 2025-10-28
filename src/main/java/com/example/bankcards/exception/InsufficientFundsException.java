package com.example.bankcards.exception;

public class InsufficientFundsException extends RuntimeException{

    public InsufficientFundsException() {
        super("Insufficient funds on your card");
    }

    public InsufficientFundsException(String message) {
        super(message);
    }
}
