package com.movieFlix.modules.user.dto.response;

import lombok.Builder;

@Builder
public record UserResponse(String name, String email)  {
}
