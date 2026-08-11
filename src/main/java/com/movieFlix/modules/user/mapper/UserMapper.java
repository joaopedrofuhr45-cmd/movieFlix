package com.movieFlix.modules.user.mapper;

import com.movieFlix.modules.user.UserEntityJpa;
import com.movieFlix.modules.user.dto.request.UserRequest;
import com.movieFlix.modules.user.dto.response.UserResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {
public static UserEntityJpa toEntityJpa (UserRequest userRequest){
    return UserEntityJpa.builder()
            .name(userRequest.name())
            .email(userRequest.email())
            .password(userRequest.password())
            .build();
}

public static UserResponse toUserResponse(UserEntityJpa userEntityJpa){
    return UserResponse.builder()
            .name(userEntityJpa.getName())
            .email(userEntityJpa.getEmail())
            .build();
}

}
