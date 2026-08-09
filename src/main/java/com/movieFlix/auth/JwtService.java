package com.movieFlix.auth;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.movieFlix.user.UserEntityJpa;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class JwtService {

    @Value("${movieFlix.security.secret}")
    private String secret;


    public String genereteTOken(UserEntityJpa userEntityJpa){
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withSubject(userEntityJpa.getEmail())
                .withClaim("userId", userEntityJpa.getId())
                .withClaim("name", userEntityJpa.getName())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .withIssuedAt(Instant.now())
                .withIssuer("Api MovieFlix")
                .sign(algorithm);
    }
}
