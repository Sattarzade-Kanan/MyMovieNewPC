package com.example.demo.controller;

import com.example.demo.entity.Movies;
import com.example.demo.service.MoviesService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/movies")
public class MoviesController {
    private final MoviesService moviesService;

    public MoviesController(MoviesService moviesService) {
        this.moviesService = moviesService;
    }
    @GetMapping("/all")
    public List<Movies> getAllMovies() {
        return moviesService.getAll();
    }
    @PostMapping("/add")
    public Movies addMovie(@RequestBody Movies newMovie){
        return moviesService.addMovie(newMovie);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Integer id){
        moviesService.deleteMovie(id);
        return"Movie Deleted!";
    }
    @GetMapping("/{id}")
    public Optional<Movies> getMovie(@PathVariable Integer id){
        return moviesService.getMovie(id);
    }
    @PutMapping("/update/{id}")
    public Optional<Movies> updateMovie(@PathVariable Integer id , @RequestBody Movies updatedMovie){
        return moviesService.updatedMovie(id, updatedMovie);
    }
//    @GetMapping("/title/{title}")
//    public List<Movies> getAllByTitle(String title){
//        return moviesService.getMoviesByTitle(title);
//    }
    @GetMapping("/pagination")
     public Page<Movies > getMoviesByPage(@RequestParam(defaultValue ="0" ) int page, @RequestParam(defaultValue = "5") int size){
        return moviesService.getMovieByPage(page, size);
    }
}
