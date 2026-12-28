package com.demo.showbooker.repository;

import com.demo.showbooker.entity.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TheatreRepository extends JpaRepository<Theatre,Long> {

    List<Theatre> findByCityId(Long cityId);
}
