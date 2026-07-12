package com.example.MovieTicket.MovieBooking.service;

import com.example.MovieTicket.MovieBooking.Exceptions.IdAlreadyExist;
import com.example.MovieTicket.MovieBooking.Exceptions.IdNotFound;
import com.example.MovieTicket.MovieBooking.Model.Movie;
import com.example.MovieTicket.MovieBooking.MovieServiceInterface;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MovieService implements MovieServiceInterface {

    List<Movie> movieList= new ArrayList<>();
    Map<String, Movie> movieIdMap= new HashMap<>();
    public List<Movie> getAllMovies() {
        return movieList;
    }

    public void addNewMovie(Movie movie) {
        if(movieIdMap.containsKey(movie.getId())) {
            throw new IdAlreadyExist("This movie is already added");
        }
            movieList.add(movie);
            movieIdMap.put(movie.getId(), movie);
    }

    public Movie getMovieById(String id) {
        if(!movieIdMap.containsKey(id)) {
            throw new IdNotFound("Id Not Found");
        }
            return movieIdMap.get(id);
    }

    public void deleteMovieById(String id) {
        if(!movieIdMap.containsKey(id)){
            throw new IdNotFound("Id Not Found");
        }
            Movie movieToBeRemoved= movieIdMap.get(id);
            movieList.remove(movieToBeRemoved);
            movieIdMap.remove(id);
    }

    public void updateMovieById(Movie topic, String id) {
        Movie movieToBeUpdated= movieIdMap.get(id);
        int indexOfMovieToBeUpdated= movieList.indexOf(movieToBeUpdated);
        movieList.set(indexOfMovieToBeUpdated, topic);
        movieIdMap.put(id, topic);
    }
}
