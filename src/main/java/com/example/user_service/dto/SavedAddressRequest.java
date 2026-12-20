package com.example.user_service.dto;

import com.example.user_service.model.Coordinates;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SavedAddressRequest(
    @NotBlank(message = "Label is required")
    String label,

    @NotBlank(message = "Address text is required")
    String addressText,

    @NotNull(message = "Coordinates are required")
    Coordinates coordinates
) {}
