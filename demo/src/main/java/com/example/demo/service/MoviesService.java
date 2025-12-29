package com.example.demo.service;

import com.example.demo.entity.Movies;
import com.example.demo.repository.MoviesRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;



@Service
public class MoviesService {//}
    private final MoviesRepository moviesRepository;

    public MoviesService(MoviesRepository moviesRepository) {
        this.moviesRepository = moviesRepository;
    }

    public List<Movies> getAll(){
        return moviesRepository.findAll();
    }
    public Movies addMovie(@RequestBody Movies newMovie){
        return moviesRepository.save(newMovie);
    }
  public String deleteMovie(@PathVariable Integer id){
        if (moviesRepository.existsById(id)){
            moviesRepository.deleteById(id);
            return "Movie Deleted!";
        }
        return "Error";
  }


     public Optional<Movies> getMovie(@PathVariable Integer id){
        return moviesRepository.findById(id);
     }
//       public List<Movies> getMoviesByTitle(String title){
//        return moviesRepository.getAllMoviesByTitle(title);
//       }
    //Pageable
    public Page<Movies> getMovieByPage(@PathVariable int page, @PathVariable int size){
        Pageable pageable = PageRequest.of(page, size);
        return moviesRepository.findAll(pageable);
    }
    public Optional<Movies> updatedMovie(@PathVariable Integer id, @RequestBody Movies updatedMovie) {
        return moviesRepository.findById(id).map(exsisting -> {
            exsisting.setTitle(updatedMovie.getTitle());
            exsisting.setDuration(updatedMovie.getDuration());
            exsisting.setReleaseDate(updatedMovie.getReleaseDate());
            exsisting.setGenre(updatedMovie.getGenre());
            return moviesRepository.save(updatedMovie);
        });
    }

}
