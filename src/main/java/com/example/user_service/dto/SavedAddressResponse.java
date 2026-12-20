package com.example.user_service.dto;

import com.example.user_service.model.Coordinates;
import java.util.UUID;

public record SavedAddressResponse(
    UUID id,
    String label,
    String addressText,
    Coordinates coordinates
) {}
