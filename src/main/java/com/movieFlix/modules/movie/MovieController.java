package com.movieFlix.modules.movie;

import com.movieFlix.modules.Streaming.EntityJpaStreaming;
import com.movieFlix.modules.category.CategoryEntityJpa;
import com.movieFlix.modules.movie.dto.request.MovieRequest;
import com.movieFlix.modules.movie.dto.response.MovieResponse;
import com.movieFlix.modules.movie.finders.FinderCategory;
import com.movieFlix.modules.movie.finders.FinderStreaming;
import com.movieFlix.modules.movie.mapper.MovieMapper;
import com.movieFlix.modules.movie.persistencia.MovieEntityJpa;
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
        return movieService.findByID(id)
                .map(movie -> ResponseEntity.ok(MovieMapper.toResponse(movie))).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> updateMovie(@Valid @PathVariable Long id,
                                                     @Valid @RequestBody MovieRequest movieRequest) {
        MovieEntityJpa movieEntityJpa = MovieMapper.toEntityJpa(movieRequest);
        return movieService.update(id, movieEntityJpa)
                .map(MovieMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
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
        Optional<MovieEntityJpa> byId = movieService.findByID(id);
        if (byId.isPresent()) {
            movieService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();

    }

}










