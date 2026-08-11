package com.movieFlix.modules.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;



    public UserEntityJpa register(UserEntityJpa userEntityJpa){
        String password = userEntityJpa.getPassword();
        userEntityJpa.setPassword(passwordEncoder.encode(password));
        return userRepository.save(userEntityJpa);
    }

}
