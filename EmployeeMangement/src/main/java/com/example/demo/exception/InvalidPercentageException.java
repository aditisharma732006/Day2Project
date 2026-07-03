package com.example.demo.exception;

public class InvalidPercentageException extends RuntimeException {
    public InvalidPercentageException(String message) {
        super(message);
    }
}