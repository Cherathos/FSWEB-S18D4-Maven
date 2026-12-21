package com.workintech.s18d1.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BurgerErrorException.class)
    public ResponseEntity<BurgerErrorResponse> handleBurgerError(
            BurgerErrorException exception) {

        log.error("Burger error: {}", exception.getMessage());

        BurgerErrorResponse response =
                new BurgerErrorResponse(exception.getMessage());

        return new ResponseEntity<>(response, exception.getHttpStatus());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BurgerErrorResponse> handleGeneralError(
            Exception exception) {

        log.error("Unexpected error: ", exception);

        BurgerErrorResponse response =
                new BurgerErrorResponse(exception.getMessage());

        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}