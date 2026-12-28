package com.demo.showbooker.service;

import com.demo.showbooker.dto.ShowRequest;
import com.demo.showbooker.entity.Movie;
import com.demo.showbooker.entity.Screen;
import com.demo.showbooker.entity.Show;
import com.demo.showbooker.exception.NotFoundException;
import com.demo.showbooker.repository.ShowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieService movieService;
    private final ScreenService screenService;

    public Show addShow(ShowRequest request) {
        Movie movie = movieService.getMovieById(request.getMovieId());
        Screen screen = screenService.getScreenById(request.getScreenId());

        Show show = Show.builder()
                .movie(movie)
                .screen(screen)
                .showDate(request.getShowDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .ticketPrice(request.getTicketPrice())
                .build();

        return showRepository.save(show);
    }

    public List<Show> getAllShow() {
        return showRepository.findAll();
    }

    public Show getShowById(Long id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Show not found with id: " + id));
    }

    public List<Show> getShowByMovie(Long movieId) {
        return showRepository.findByMovieId(movieId);
    }

}
