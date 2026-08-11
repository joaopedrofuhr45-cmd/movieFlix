package com.movieFlix.modules.auth;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.movieFlix.modules.user.UserEntityJpa;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class JwtService {

    @Value("${movieFlix.security.secret}")
    private String secret;

    public String generateToken(UserEntityJpa user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withSubject(user.getEmail())
                .withClaim("userId", user.getId())
                .withClaim("name", user.getName())
                .withIssuedAt(Instant.now())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .withIssuer("Api MovieFlix")
                .sign(algorithm);
    }

    public String validateTokenAndGetEmail(String token) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.require(algorithm)
                .withIssuer("Api MovieFlix")
                .build()
                .verify(token)
                .getSubject();
    }
}