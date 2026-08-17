package com.movieFlix.modules.streaming.mapper;



import com.movieFlix.modules.streaming.EntityJpaStreaming;
import com.movieFlix.modules.streaming.dto.request.StreamingRequest;
import com.movieFlix.modules.streaming.dto.response.StreamingResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class StreamingMapper {
    public static EntityJpaStreaming toEntityJpaStreaming(StreamingRequest request){
        return EntityJpaStreaming
                .builder()
                .name(request.name())
                .build();
    }

    public static StreamingResponse toStreamingResponse(EntityJpaStreaming response){
        return StreamingResponse
                .builder()
                .id(response.getId())
                .name(response.getName())
                .build();
    }
}