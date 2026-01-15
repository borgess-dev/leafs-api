package com.codice.leafs.modules.authentication.application.dtos.responses;

import java.time.LocalDateTime;
import java.util.UUID;

public record UpdateUserResponse(
        UUID id,
        String name,
        String username,
        String email,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
