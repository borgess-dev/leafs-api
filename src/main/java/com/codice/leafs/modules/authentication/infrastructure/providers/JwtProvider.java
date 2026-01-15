package com.codice.leafs.modules.authentication.infrastructure.providers;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.codice.leafs.modules.authentication.domain.providers.IJwtProvider;
import org.springframework.beans.factory.annotation.Value;

import java.io.UnsupportedEncodingException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

public class JwtProvider implements IJwtProvider {

    @Value("${com.codice.leafs.tokens.secrets.access}")
    private String accessTokenSecret;

    @Value("${com.codice.leafs.tokens.time.access}")
    private Short accessTokenDuration;

    public String generateAccessToken(UUID subject) {
        try {
            return JWT
                    .create()
                    .withSubject(subject.toString())
                    .withIssuedAt(Date.from(Instant.now()))
                    .withExpiresAt(Date.from(Instant.now().plus(this.accessTokenDuration, ChronoUnit.HOURS)))
                    .sign(Algorithm.HMAC256(this.accessTokenSecret));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public String validateToken(String token){
        try {
            token = token.replace("Bearer ", "");
            Algorithm algorithm = Algorithm.HMAC256(this.accessTokenSecret);
            return JWT.require(algorithm).build().verify(token).getSubject();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        } catch (TokenExpiredException e) {
            e.printStackTrace();
            return "";
        }
    }

    public UUID getSubject(String token) {
        return UUID.fromString(JWT.decode(token).getSubject());
    }

    @Override
    public Long getExpiration(String token) {
        return JWT.decode(token).getExpiresAt().getTime();
    }

}
