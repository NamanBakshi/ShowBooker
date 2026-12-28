package com.demo.showbooker.service;

import com.demo.showbooker.dto.TheatreRequest;
import com.demo.showbooker.entity.City;
import com.demo.showbooker.entity.Theatre;
import com.demo.showbooker.repository.TheatreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final CityService cityService;

    public String addTheatres(List<TheatreRequest> request)
    {

        for(TheatreRequest theatreRequest: request)
        {
            City city= cityService.getCityById(theatreRequest.getCityId());

            Theatre theatre=Theatre.builder()
                    .name(theatreRequest.getName())
                    .address(theatreRequest.getAddress())
                    .city(city) // todo: y is entire city getting added here, dont we jsut need the city id ?
                    .build();

            theatreRepository.save(theatre);
        }

        return "Theatres added successfully";
    }

    public List<Theatre> getAllTheatres()
    {
        return theatreRepository.findAll();
    }

    public Theatre getTheatreById(Long id)
    {
        return theatreRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Theatre not found with id: "+id));

    }

    public List<Theatre> getTheatreByCity(Long cityId)
    {
        return theatreRepository.findByCityId(cityId);
    }
}
