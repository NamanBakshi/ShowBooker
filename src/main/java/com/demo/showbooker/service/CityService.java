package com.demo.showbooker.service;

import com.demo.showbooker.dto.CityRequest;
import com.demo.showbooker.entity.City;
import com.demo.showbooker.exception.ConflictException;
import com.demo.showbooker.exception.NotFoundException;
import com.demo.showbooker.repository.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;

    // All-or-nothing: one transaction, so if any city fails none are saved
    @Transactional
    public List<City> addCities(List<CityRequest> requests) {
        List<City> cities = requests.stream()
                .map(request -> {
                    String name = request.getName().trim();
                    if (cityRepository.existsByNameIgnoreCase(name)) {
                        throw new ConflictException("City already exists: " + name);
                    }
                    return City.builder().name(name).build();
                })
                .toList();

        return cityRepository.saveAll(cities);
    }

    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    public City getCityById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("City not found with id: " + id));
    }
}
