package com.demo.showbooker.repository;

import com.demo.showbooker.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show,Long> {

    List<Show> findByMovieId(Long MovieId);

}
