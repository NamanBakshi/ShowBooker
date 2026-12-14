package com.demo.showbooker.controller;

import com.demo.showbooker.entity.Movie;
import com.demo.showbooker.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping
    public ResponseEntity<Page<Movie>> getAllMovies(@PageableDefault(size = 20, sort = "title") Pageable pageable) {
        return ResponseEntity.ok(movieService.getAllMovies(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    // Add one or more movies (send a single movie as a one-element array)
    @PostMapping("/add")
    public ResponseEntity<String> addMovies(
            @RequestBody List<Movie> movies) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movieService.addMovies(movies).size() + " Movies added successfully");
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Movie>> searchMovies(@RequestParam String title,
                                                    @PageableDefault(size = 20, sort = "title") Pageable pageable) {
        return ResponseEntity.ok(movieService.searchByTitle(title, pageable));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<Page<Movie>> getByGenre(@PathVariable String genre,
                                                  @PageableDefault(size = 20, sort = "title") Pageable pageable) {
        return ResponseEntity.ok(movieService.getByGenre(genre, pageable));
    }

    @GetMapping("/language/{language}")
    public ResponseEntity<Page<Movie>> getByLanguage(@PathVariable String language,
                                                     @PageableDefault(size = 20, sort = "title") Pageable pageable) {
        return ResponseEntity.ok(movieService.getByLanguage(language, pageable));
    }
}
