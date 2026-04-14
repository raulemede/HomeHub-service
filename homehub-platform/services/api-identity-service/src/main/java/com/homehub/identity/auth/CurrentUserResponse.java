package com.homehub.identity.auth;

import java.util.Set;
import java.util.UUID;

public record CurrentUserResponse(
        UUID id,
        String email,
        String fullName,
        Set<String> roles
) {
}
