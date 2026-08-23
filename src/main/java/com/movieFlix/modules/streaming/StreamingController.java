package com.movieFlix.modules.streaming;

import com.movieFlix.modules.streaming.dto.request.StreamingRequest;
import com.movieFlix.modules.streaming.dto.response.StreamingResponse;
import com.movieFlix.modules.streaming.mapper.StreamingMapper;
import com.movieFlix.shared.exceptions.ResourceNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController()
@RequestMapping("/movieFlix/Streaming")
@RequiredArgsConstructor
public class StreamingController {
    private final StreamingService streamingService;

    @GetMapping
    public ResponseEntity<List<StreamingResponse>> getAllStreamings() {
        List<StreamingResponse> streamings = streamingService.findAllStreamings().stream().map(StreamingMapper::toStreamingResponse).toList();
        return ResponseEntity.ok(streamings);
    }

    @PostMapping
    public ResponseEntity<StreamingResponse> create(@Valid @RequestBody StreamingRequest request) {
        EntityJpaStreaming entityJpaStreaming = StreamingMapper.toEntityJpaStreaming(request);
        EntityJpaStreaming savedStreaming = streamingService.createStreaming(entityJpaStreaming);
        return ResponseEntity.status(HttpStatus.CREATED).body(StreamingMapper.toStreamingResponse(savedStreaming));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> findById(@PathVariable Long id) {
        EntityJpaStreaming streaming = streamingService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Streaming não encontrado"));
        return ResponseEntity.ok(StreamingMapper.toStreamingResponse(streaming));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteByStreamingId(@PathVariable Long id) {
        streamingService.deleteStreaming(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}