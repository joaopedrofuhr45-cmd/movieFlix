package com.movieFlix.modules.streaming.dto.response;

import lombok.Builder;

@Builder
public record StreamingResponse(Long id, String name) {
}