package com.movieFlix.modules.category.mapper;
import com.movieFlix.modules.category.CategoryEntityJpa;
import com.movieFlix.modules.category.dto.Request.CategoryRequest;

import com.movieFlix.modules.category.dto.Response.CategoryResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CategoryMapper {
    public static CategoryEntityJpa toCategoryEntityJpa(CategoryRequest request){
        return CategoryEntityJpa
                .builder()
                .name(request.name())
                .build();
    }


    public static CategoryResponse toCategoryResponse(CategoryEntityJpa response){
        return  CategoryResponse
                .builder()
                .id(response.getId())
                .name(response.getName())
                .build();
    }

}
