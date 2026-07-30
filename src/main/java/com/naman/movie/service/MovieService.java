package com.naman.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.naman.movie.repository.MovieRepository;
import com.naman.movie.model.Movie;

@Service
public class MovieService {

    private MovieRepository repo;

    @Autowired
    public void setRepo(MovieRepository repo){
        this.repo = repo;
    }
    
    public int addMovie(Movie movie){

        if (movie.getRuntime() <= 0){
            return 2;
        }
        try{
            repo.insert(movie);
            return 0;
        }
        catch(DuplicateKeyException e){
            return 1;
        }
        catch(DataAccessException e){
            return 2;
        }
    }

    public List<Movie> searchMovie(String str){
        Integer year = null;
        try{
            year = Integer.parseInt(str);
        }
        catch(NumberFormatException e){

        }
        return repo.search(str, year);
    }

    public List<Movie> filterByGenre(String genre){
        return repo.filterByGenre(genre);
    }

    public List<Movie> all(){
        return repo.returnAll();
    }

    public Movie searchById(int id){
        
        List<Movie> result = repo.searchById(id);
        if (result.isEmpty()){
            return null;
        }
        return result.get(0);
    }

    public boolean deleteById(int id){
        if (searchById(id) == null){
            return false;
        }
        repo.deleteById(id);
        return true;
    }

    public boolean updateMovie(Movie movie, int id){
        if (searchById(id) == null){
            return false;
        }
        repo.updateMovie(movie, id);
        return true;
    }
    public List<String> getGenres(){
        return repo.getGenres();
    }
}
