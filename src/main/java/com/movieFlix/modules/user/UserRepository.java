package com.movieFlix.modules.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntityJpa, Long> {
    Optional<UserEntityJpa> findUserByEmail(String email);
}