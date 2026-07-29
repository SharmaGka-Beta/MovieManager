package com.naman.movie.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
    
    @PostMapping("/movies")
    public String addMovie(@RequestBody Movie movie){
        if (service.addMovie(movie) == true){
            return "Added Successfully";
        }
        return "Could not add movie. Movie already exists";
    }
}
