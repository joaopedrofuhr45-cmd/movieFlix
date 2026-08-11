package com.movieFlix.modules.movie.finders;

import com.movieFlix.modules.Streaming.EntityJpaStreaming;
import com.movieFlix.modules.Streaming.StreamingJpaRepository;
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
