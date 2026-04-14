package com.homehub.property.dto;

import jakarta.validation.constraints.NotBlank;

public record OwnerRequest(
        @NotBlank String name,
        String email,
        String phone
) {
}
