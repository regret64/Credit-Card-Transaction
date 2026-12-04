package com.exception;

public class InvalidCreditCardException extends RuntimeException {

    public InvalidCreditCardException(String meessage) {
        super(meessage);
    }
}