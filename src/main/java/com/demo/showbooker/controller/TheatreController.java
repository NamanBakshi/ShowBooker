package com.demo.showbooker.controller;

import com.demo.showbooker.dto.TheatreRequest;
import com.demo.showbooker.entity.Theatre;
import com.demo.showbooker.service.TheatreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/theatres")
@RequiredArgsConstructor
public class TheatreController {

    private final TheatreService theatreService;

    @PostMapping
    public ResponseEntity<String> addTheatres(@RequestBody List<TheatreRequest> theatreList){
        return ResponseEntity.status(201).body(theatreService.addTheatres(theatreList));
    }

    @GetMapping
    public ResponseEntity<List<Theatre>> getAllTheatres()
    {
        return ResponseEntity.ok(theatreService.getAllTheatres());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Theatre> getTheatreById(@PathVariable Long id)
    {
        return ResponseEntity.ok(theatreService.getTheatreById(id));
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Theatre>> getTheatreByCity(@PathVariable Long cityId)
    {
        return ResponseEntity.ok(theatreService.getTheatreByCity(cityId));
    }


}
