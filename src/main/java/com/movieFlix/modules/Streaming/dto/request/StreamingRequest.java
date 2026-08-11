package com.movieFlix.modules.Streaming.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record StreamingRequest(
        @NotBlank(message = "Nome é obrigatório")
        String name
) {
}