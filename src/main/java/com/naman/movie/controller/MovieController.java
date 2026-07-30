package com.naman.movie.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

    @GetMapping("/movies")
    public List<Movie> home(){
        return service.all();
    }
    
    @PostMapping("/movies/add")
    public String addMovie(@RequestBody Movie movie){
        if (service.addMovie(movie) == 0){
            return "Added Successfully";
        }
        else if(service.addMovie(movie) == 1){
            return "Could not add movie. Movie already exists";
        }
        else if(service.addMovie(movie) == 2){
            return "Invalid Entries";
        }
        return null;
    }

    @GetMapping("/movies/search")
    public List<Movie> searchMovie(@RequestParam String q){
        return service.searchMovie(q);
    }

    @GetMapping("/movies/genre/{genre}")
    public List<Movie> filterByGenre(@PathVariable String genre){
        return service.filterByGenre(genre);
    }

    @GetMapping("/movies/year/{year}")
    public List<Movie> filterByRelease(@PathVariable int year){
        return service.filterByRelease(year);
    }

    @GetMapping("/movies/{id}")
    public Movie searchById(@PathVariable int id){
        return service.searchById(id);
    }

    @DeleteMapping("/movies/{id}")
    public String deleteById(@PathVariable int id){

        if (service.deleteById(id) == false){
            return "Movie not found";
        }
        return "Deleted Successfully";
    }

    @PutMapping("/movies/{id}")
    public String updateMovie(@RequestBody Movie movie, @PathVariable int id){

        if (service.updateMovie(movie, id) == false){
            return "Movie not found";
        }
        return "Updated Successfully";
    }
    @GetMapping("/movies/genres")
    public List<String> getGenres(){
        return service.getGenres();
    }
}
