package com.movieFlix.modules.category;

import com.movieFlix.modules.category.mapper.CategoryMapper;
import com.movieFlix.modules.category.dto.Request.CategoryRequest;
import com.movieFlix.modules.category.dto.Response.CategoryResponse;
import com.movieFlix.shared.exceptions.ResourceNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/movieFlix/Category")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;


    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getALLCategories() {
        List<CategoryResponse> categories = categoryService.findAlLCategories().stream().map(CategoryMapper::toCategoryResponse).toList();
        return ResponseEntity.ok(categories);
    }


    @PostMapping
    public ResponseEntity<CategoryResponse> create(@Valid @RequestBody CategoryRequest request) {
        CategoryEntityJpa categoryEntityJpa = CategoryMapper.toCategoryEntityJpa(request);
        CategoryEntityJpa savedCategory = categoryService.createCategory(categoryEntityJpa);
        return ResponseEntity.status(HttpStatus.CREATED).body(CategoryMapper.toCategoryResponse(savedCategory));


    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponse> findById(@PathVariable Long id) {
        CategoryEntityJpa category = categoryService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada"));
        return ResponseEntity.ok(CategoryMapper.toCategoryResponse(category));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteByCategoryId(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


}

