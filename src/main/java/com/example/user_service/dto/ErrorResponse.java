package com.example.user_service.dto;

import java.time.OffsetDateTime;
import java.util.Map;

public record ErrorResponse(
    int status,
    String error,
    String message,
    OffsetDateTime timestamp,
    Map<String, String> validationErrors
) {
    public ErrorResponse(int status, String error, String message) {
        this(status, error, message, OffsetDateTime.now(), null);
    }
}
