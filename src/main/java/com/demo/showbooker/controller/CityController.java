package com.demo.showbooker.controller;

import com.demo.showbooker.dto.CityRequest;
import com.demo.showbooker.entity.City;
import com.demo.showbooker.service.CityService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    // Add one or more cities (send a single city as a one-element array)
    @PostMapping
    public ResponseEntity<List<City>> addCities(
            @RequestBody @NotEmpty @Size(max = 50) List<@Valid CityRequest> cities) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cityService.addCities(cities));
    }

    @GetMapping
    public ResponseEntity<List<City>> getAllCities() {
        return ResponseEntity.ok(cityService.getAllCities());
    }

    @GetMapping("/{id}")
    public ResponseEntity<City> getCityById(@PathVariable Long id) {
        return ResponseEntity.ok(cityService.getCityById(id));
    }
}
