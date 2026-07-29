package com.naman.movie.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.naman.movie.model.Movie;

@Repository
public class MovieRepository {
    
    private JdbcTemplate template;

    @Autowired
    public void setTemplate(JdbcTemplate template){
        this.template = template;
    }

    public JdbcTemplate getTemplate(){
        return template;
    }

    public void insert(Movie movie){
        
        String str = "insert into movies (mname, lead, runtime, release_date, genre) values (?, ?, ?, ?, ?)";

        template.update(str, movie.getName(), movie.getLead(), movie.getRuntime(), movie.getRelease(), movie.getGenre());

    }
}
