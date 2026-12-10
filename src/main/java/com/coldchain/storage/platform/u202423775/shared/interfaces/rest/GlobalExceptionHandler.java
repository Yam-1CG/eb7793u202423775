package com.coldchain.storage.platform.u202423775.shared.interfaces.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.dao.OptimisticLockingFailureException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<MessageResource> handleIllegalArgument(
            IllegalArgumentException exception) {

        return ResponseEntity.badRequest()
                .body(new MessageResource(exception.getMessage()));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MessageResource> handleInvalidRequest(
            HttpMessageNotReadableException exception) {

        return ResponseEntity.badRequest()
                .body(new MessageResource("Invalid request body"));
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<MessageResource> handleConflict(
            OptimisticLockingFailureException exception) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new MessageResource("Concurrent update conflict"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageResource> handleException(
            Exception exception) {

        return ResponseEntity.internalServerError()
                .body(new MessageResource("Internal server error"));
    }
}