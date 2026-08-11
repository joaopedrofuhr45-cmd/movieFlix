package com.movieFlix.modules.movie.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record MovieRequest(
        @NotBlank(message = "Título é obrigatório")
        String title,

        @NotBlank(message = "Descrição é obrigatória")
        String descripition,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
        @PastOrPresent(message = "Data de lançamento não pode ser no futuro")
        LocalDate realeseDate,

        @DecimalMin(value = "0.0", message = "Nota mínima é 0")
        @DecimalMax(value = "10.0", message = "Nota máxima é 10")
        double rating,

        @NotEmpty(message = "Filme precisa ter pelo menos uma categoria")
        List<Long> category,

        List<Long> streaming
) {
}