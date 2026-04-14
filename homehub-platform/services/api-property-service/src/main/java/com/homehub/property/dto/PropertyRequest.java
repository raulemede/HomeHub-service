package com.homehub.property.dto;

import com.homehub.property.domain.PropertyStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PropertyRequest(
        @NotNull UUID ownerId,
        @NotBlank String name,
        @NotBlank String code,
        String addressLine1,
        String city,
        String state,
        String postalCode,
        @NotNull PropertyStatus status
) {
}
