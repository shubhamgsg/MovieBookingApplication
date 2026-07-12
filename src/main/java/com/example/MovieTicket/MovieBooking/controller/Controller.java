package com.example.MovieTicket.MovieBooking.controller;

import com.example.MovieTicket.MovieBooking.Model.Movie;
import com.example.MovieTicket.MovieBooking.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class Controller {

    @Autowired
    MovieService ms;

    @GetMapping("/ticket/movies")
    public List<Movie> getAllMovies(){
        return ms.getAllMovies();
    }

    @PostMapping("/ticket/movie")
    public void addNewMovie(@Valid @RequestBody Movie movie, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            throw new RuntimeException("Request body has errors");
        }
            ms.addNewMovie(movie);
    }

    @GetMapping("/ticket/movie/{id}")
    public Movie getMovieById(@PathVariable String id){
        return ms.getMovieById(id);
    }

    @DeleteMapping("/ticket/movie/{id}")
    public void deleteMovieById(@PathVariable String id){
        ms.deleteMovieById(id);
    }

    @PutMapping("/ticket/update/{id}")
    public void updateMovieById(@Valid @RequestBody Movie topic, @PathVariable String id){
        ms.updateMovieById(topic, id);
    }
}
