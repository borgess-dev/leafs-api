package com.codice.leafs.modules.authentication.domain.providers;

import java.util.UUID;

public interface IJwtProvider {

    String generateAccessToken(UUID subject);

    UUID getSubject(String token);

    String validateToken(String token);

    Long getExpiration(String token);

}
