package com.example.demo.controller;

import com.example.demo.service.MoviesService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/movies")
public class MoviesPageController {
    private final MoviesService moviesService;

    public MoviesPageController(MoviesService moviesService) {
        this.moviesService = moviesService;
    }
@GetMapping
    public String list(Model model){
      model.addAttribute("movies" , moviesService.getAll());
      return "movies/list";
}
}
