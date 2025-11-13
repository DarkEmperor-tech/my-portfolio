package com.example.chatbot.exception;

public class AccessDeniedAppException extends RuntimeException {

    public AccessDeniedAppException(String message) {
        super(message);
    }
}
