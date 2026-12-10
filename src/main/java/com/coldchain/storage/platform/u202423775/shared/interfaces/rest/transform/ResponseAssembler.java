package com.coldchain.storage.platform.u202423775.shared.interfaces.rest.transform;

import com.coldchain.storage.platform.u202423775.shared.application.result.ApplicationError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseAssembler {

    public static ResponseEntity<?> fromError(ApplicationError error) {

        HttpStatus status = switch (error.code()) {
            case "VALIDATION_ERROR" -> HttpStatus.BAD_REQUEST;
            case "NOT_FOUND" -> HttpStatus.NOT_FOUND;
            case "CONFLICT" -> HttpStatus.CONFLICT;
            case "BUSINESS_RULE_VIOLATION" -> HttpStatus.UNPROCESSABLE_ENTITY;
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };

        return ResponseEntity.status(status)
                .body(ErrorAssembler.toResource(error));
    }
}