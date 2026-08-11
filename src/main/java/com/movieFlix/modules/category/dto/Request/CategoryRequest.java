package com.movieFlix.modules.category.dto.Request;



import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record CategoryRequest(
        @NotBlank(message = "Nome é obrigatório")
        String name
) {
}