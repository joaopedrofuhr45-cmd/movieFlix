package com.movieFlix.user;

import com.movieFlix.auth.JwtService;
import com.movieFlix.user.dto.request.LoginRequest;
import com.movieFlix.user.dto.request.UserRequest;
import com.movieFlix.user.dto.response.LoginResponse;
import com.movieFlix.user.dto.response.UserResponse;
import com.movieFlix.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@RequestBody UserRequest userRequest) {
        UserEntityJpa register = userService.register(UserMapper.toEntityJpa(userRequest));
        return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toUserResponse(register));
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password());
        Authentication authenticate = authenticationManager.authenticate(userAndPass);

        UserEntityJpa user = (UserEntityJpa) authenticate.getPrincipal();
        String token = jwtService.genereteTOken(user);
        return ResponseEntity.ok(new LoginResponse(token));

    }
}
