package com.naman.movie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.naman.movie.model.Movie;
import com.naman.movie.service.MovieService;

@RestController
public class MovieController {

    private MovieService service;

    @Autowired
    public void setService(MovieService service){
        this.service = service;
    }

    @GetMapping("/")
    public List<Movie> home(){
        return service.all();
    }
    
    @PostMapping("/movies")
    public String addMovie(@RequestBody Movie movie){
        if (service.addMovie(movie) == true){
            return "Added Successfully";
        }
        return "Could not add movie. Movie already exists";
    }

    @GetMapping("/movies/search")
    public List<Movie> searchMovie(@RequestParam String str){
        return service.searchMovie(str);
    }

    @GetMapping("/movies/genre/{genre}")
    public List<Movie> filterByGenre(@PathVariable String genre){
        return service.filterByGenre(genre);
    }

    @GetMapping("/movies/year/{year}")
    public List<Movie> filterByRelease(@PathVariable int year){
        return service.filterByRelease(year);
    }
}
