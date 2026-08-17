package com.movieFlix.modules.movie.finders;

import com.movieFlix.modules.streaming.EntityJpaStreaming;
import com.movieFlix.modules.streaming.StreamingJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FinderStreaming {

    private final StreamingJpaRepository streamingJpaRepository;

    public List<EntityJpaStreaming> findAllStreamingId (List<Long> id){
        return streamingJpaRepository.findAllById(id);
    }

}
