package com.workintech.s18d1.exceptions;

import org.springframework.http.HttpStatus;

public class BurgerErrorException extends RuntimeException {

    private final HttpStatus httpStatus;

    public BurgerErrorException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}