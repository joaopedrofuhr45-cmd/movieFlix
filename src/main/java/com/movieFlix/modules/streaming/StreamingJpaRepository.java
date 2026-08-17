package com.movieFlix.modules.streaming;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StreamingJpaRepository extends JpaRepository<EntityJpaStreaming, Long> {
}