package com.deepanshu.resume_backend.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.deepanshu.resume_backend.exception.impl.InvalidJwtKeyException;
import com.deepanshu.resume_backend.exception.impl.UnauthorizedException;


/*
TODO:  learn about this complete & unauthorized exceptions globally and this exception and annotation
*/
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Map<String,String> handleUnauthorized(UnauthorizedException ex) {
        return Map.of("error", "Invalid or expired token");
    }

    @ExceptionHandler(InvalidJwtKeyException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String,String> handleInvalidJwtKey(InvalidJwtKeyException ex) {
        return Map.of("error", "Invalid JWT key configuration");
    }
}
