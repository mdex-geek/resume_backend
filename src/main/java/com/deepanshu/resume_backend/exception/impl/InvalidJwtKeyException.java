package com.deepanshu.resume_backend.exception.impl;

public class InvalidJwtKeyException extends RuntimeException {
    public InvalidJwtKeyException(String message) {
        super(message);
    }

    public InvalidJwtKeyException(String message, Throwable cause) {
        super(message, cause);
    }
}