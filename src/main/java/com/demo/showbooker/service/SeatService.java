package com.demo.showbooker.service;

import com.demo.showbooker.dto.SeatRequest;
import com.demo.showbooker.entity.Seat;
import com.demo.showbooker.exception.NotFoundException;
import com.demo.showbooker.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenService screenService;

    public Seat addSeat(SeatRequest seatRequest){
        Seat seat = Seat.builder()
                .seatNumber(seatRequest.getSeatNumber())
                .row(seatRequest.getRow())
                .col(seatRequest.getCol())
                .seatType(seatRequest.getSeatType())
                .screen(screenService.getScreenById(seatRequest.getScreenId()))
                .build();

        return seatRepository.save(seat);

    }

    public List<Seat> getSeatsByScreen(Long screenId) {
        return seatRepository.findByScreenId(screenId);
    }

    public Seat getSeatById(Long id) {
        return seatRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Seat not found with id: " + id));

    }
}
