package com.movieFlix.modules.movie;

import com.movieFlix.modules.streaming.EntityJpaStreaming;
import com.movieFlix.modules.category.CategoryEntityJpa;
import com.movieFlix.modules.movie.dto.request.MovieRequest;
import com.movieFlix.modules.movie.dto.response.MovieResponse;
import com.movieFlix.modules.movie.finders.FinderCategory;
import com.movieFlix.modules.movie.finders.FinderStreaming;
import com.movieFlix.modules.movie.mapper.MovieMapper;
import com.movieFlix.modules.movie.persistencia.MovieEntityJpa;
import com.movieFlix.shared.exceptions.ResourceNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("movieFlix/Movie")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;
    private final FinderCategory finderCategory;
    private final FinderStreaming finderStreaming;

    @PostMapping("saver")
    public ResponseEntity<MovieResponse> Create(@Valid @RequestBody MovieRequest movieRequest) {
        List<CategoryEntityJpa> categories = finderCategory.findAllById(movieRequest.category());
        List<EntityJpaStreaming> streamings = finderStreaming.findAllStreamingId(movieRequest.streaming());

        MovieEntityJpa movie = MovieMapper.toEntityJpa(movieRequest);
        movie.setCategories(categories);
        movie.setStreamings(streamings);

        MovieEntityJpa saved = movieService.saved(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(MovieMapper.toResponse(saved));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> findById(@PathVariable Long id) {
        MovieEntityJpa movie = movieService.findByID(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filme não encontrado"));
        return ResponseEntity.ok(MovieMapper.toResponse(movie));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> updateMovie(@PathVariable Long id,
                                                     @Valid @RequestBody MovieRequest movieRequest) {
        MovieEntityJpa movieEntityJpa = MovieMapper.toEntityJpa(movieRequest);
        MovieEntityJpa updated = movieService.update(id, movieEntityJpa)
                .orElseThrow(() -> new ResourceNotFoundException("Filme não encontrado"));
        return ResponseEntity.ok(MovieMapper.toResponse(updated));
    }


    @GetMapping("/Search")
    public ResponseEntity<List<MovieResponse>> findByCategory(@RequestParam Long category) {
        List<MovieResponse> movies = movieService.findByCategories(category)
                .stream()
                .map(MovieMapper::toResponse)
                .toList();
        return ResponseEntity.ok(movies);
    }


    @DeleteMapping("{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        movieService.findByID(id)
                .orElseThrow(() -> new ResourceNotFoundException("Filme não encontrado"));
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }

}










