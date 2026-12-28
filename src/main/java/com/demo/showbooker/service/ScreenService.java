package com.demo.showbooker.service;

import com.demo.showbooker.dto.ScreenRequest;
import com.demo.showbooker.entity.Screen;
import com.demo.showbooker.exception.NotFoundException;
import com.demo.showbooker.repository.ScreenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreService theatreService;

    // One transaction: all-or-nothing, and repeated theatre lookups hit the first-level cache
    @Transactional
    public List<Screen> addScreens(List<ScreenRequest> screenRequests)
    {
        List<Screen> screens = screenRequests.stream()
                .map(screenRequest -> Screen.builder()
                        .name(screenRequest.getName())
                        .totalSeats(screenRequest.getTotalSeats())
                        .theatre(theatreService.getTheatreById(screenRequest.getTheatreId()))
                        .build())
                .toList();

        return screenRepository.saveAll(screens);
    }

    public List<Screen> getAllScreen()
    {
        return screenRepository.findAll();
    }

    public Screen getScreenById(Long id)
    {
        return screenRepository.findById(id)
                .orElseThrow(()->new NotFoundException("Screen not found with id: " + id));

    }

    public List<Screen> getScreenByTheatre(Long theatreId)
    {
        return screenRepository.findByTheatreId(theatreId);
    }
}
