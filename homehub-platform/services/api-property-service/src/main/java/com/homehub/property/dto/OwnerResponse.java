package com.homehub.property.dto;

import java.util.UUID;

public record OwnerResponse(UUID id, String name, String email, String phone) {
}
