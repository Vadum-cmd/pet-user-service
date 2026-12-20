package com.example.user_service.dto;

import com.example.user_service.model.UserStatus;
import java.time.OffsetDateTime;
import java.util.UUID;

public record UserResponse(
    UUID id,
    String email,
    String firstName,
    String lastName,
    String phone,
    UserStatus status,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {}
