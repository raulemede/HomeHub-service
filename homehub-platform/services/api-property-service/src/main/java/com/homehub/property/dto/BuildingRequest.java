package com.homehub.property.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record BuildingRequest(
        @NotNull UUID propertyId,
        @NotBlank String name,
        @NotBlank String code
) {
}
