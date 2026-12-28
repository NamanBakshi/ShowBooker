package com.demo.showbooker.controller;

import com.demo.showbooker.dto.ScreenRequest;
import com.demo.showbooker.entity.Screen;
import com.demo.showbooker.service.ScreenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/screens")
@RequiredArgsConstructor
public class ScreenController {

    private final ScreenService screenService;

    @PostMapping
    public ResponseEntity<List<Screen>> addScreen(@RequestBody List<ScreenRequest> screen) {
        return ResponseEntity.status(HttpStatus.CREATED).body(screenService.addScreens(screen));
    }

    @GetMapping
    public ResponseEntity<List<Screen>> getAllScreens() {
        return ResponseEntity.ok(screenService.getAllScreen());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Screen> getScreenById(@PathVariable Long id) {
        return ResponseEntity.ok(screenService.getScreenById(id));
    }

    @GetMapping("/theatre/{theatreId}")
    public ResponseEntity<List<Screen>> getScreenByTheatreId(@PathVariable Long theatreId) {
        return ResponseEntity.ok(screenService.getScreenByTheatre(theatreId));
    }
}
