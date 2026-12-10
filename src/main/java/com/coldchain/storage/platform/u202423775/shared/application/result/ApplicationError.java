package com.coldchain.storage.platform.u202423775.shared.application.result;

public record ApplicationError(
        String code,
        String message,
        String details
) {

    public ApplicationError(String code, String message) {
        this(code, message, null);
    }
}