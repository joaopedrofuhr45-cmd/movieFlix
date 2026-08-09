package com.movieFlix.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntityJpa, Long> {
    Optional<UserDetails> findUserByEmail(String email);
}
