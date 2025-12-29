package com.example.demo.repository;

import com.example.demo.entity.Movies;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MoviesRepository extends JpaRepository<Movies, Integer> {
//      List<Movies> getAllMoviesByTitle(String title);
    Page<Movies> findAll(Pageable pageable);
}
