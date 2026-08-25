package com.movieFlix.modules.category;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    @Test
    void deveRetornarCategoriaQuandoIdExiste() {
        // arrange
        CategoryEntityJpa categoriaFalsa = CategoryEntityJpa.builder()
                .id(1L)
                .name("Ação")
                .build();

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(categoriaFalsa));

        // act
        Optional<CategoryEntityJpa> resultado = categoryService.findById(1L);

        // assert
        assertTrue(resultado.isPresent());
        assertEquals("Ação", resultado.get().getName());
    }


    @Test
    void deveRetornarVazioQuandoIdNaoExiste() {
        // arrange
        when(categoryRepository.findById(99L)).thenReturn(Optional.empty());

        // act
        Optional<CategoryEntityJpa> resultado = categoryService.findById(99L);

        // assert
        assertFalse(resultado.isPresent());
    }


    @Test
    void deveSalvarCategoriaCorretamente() {
        // arrange
        CategoryEntityJpa categoriaParaSalvar = CategoryEntityJpa.builder()
                .name("Terror")
                .build();

        CategoryEntityJpa categoriaSalva = CategoryEntityJpa.builder()
                .id(1L)
                .name("Terror")
                .build();

        when(categoryRepository.save(categoriaParaSalvar)).thenReturn(categoriaSalva);

        // act
        CategoryEntityJpa resultado = categoryService.createCategory(categoriaParaSalvar);

        // assert
        assertEquals(1L, resultado.getId());
        assertEquals("Terror", resultado.getName());
    }

    @Test
    void deveSalvarCategoriaIncorretamente(){
        CategoryEntityJpa categoriaParaSalvar  = CategoryEntityJpa.builder()
                .name("terror")
                .build();

        when(categoryRepository.save(categoriaParaSalvar))
                .thenThrow(new RuntimeException("Erro ao salvar no banco"));

        // act + assert
        assertThrows(RuntimeException.class, () -> {
            categoryService.createCategory(categoriaParaSalvar);
        });
    }
}