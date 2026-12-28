package com.demo.showbooker.controller;

import com.demo.showbooker.dto.ShowRequest;
import com.demo.showbooker.entity.Show;
import com.demo.showbooker.service.ShowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/shows")
@RequiredArgsConstructor
public class ShowController {

    private final ShowService showService;

    @PostMapping
    public ResponseEntity<Show> addShow(@RequestBody ShowRequest show) {
        Show savedShow = showService.addShow(show);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedShow);
    }

    @GetMapping
    public ResponseEntity<List<Show>> getAllShows() {
        return ResponseEntity.ok(showService.getAllShow());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowById(id));
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Show>> getShowByMovie(@PathVariable Long movieId) {
        return ResponseEntity.ok(showService.getShowByMovie(movieId));
    }
}
