package com.codice.leafs.modules.posts.application.dtos.responses;

import java.time.LocalDateTime;
import java.util.UUID;

public record UpdatePostResponse(
        UUID id,
        String content,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
