package com.movieFlix.auth;

import com.movieFlix.auth.dto.request.LoginRequest;
import com.movieFlix.auth.dto.response.LoginResponse;
import com.movieFlix.user.UserEntityJpa;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movieFlix/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        UsernamePasswordAuthenticationToken credentials =
                new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password());

        Authentication authenticated = authenticationManager.authenticate(credentials);
        UserEntityJpa user = (UserEntityJpa) authenticated.getPrincipal();

        return ResponseEntity.ok(new LoginResponse(jwtService.generateToken(user)));
    }
}