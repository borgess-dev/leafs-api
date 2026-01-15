package com.codice.leafs.modules.authentication.application.dtos.responses;

public record SignInResponse(
        String accessToken,
        Long expiresAt
) {
}
