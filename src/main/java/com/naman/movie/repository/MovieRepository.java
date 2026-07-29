package com.naman.movie.repository;

import java.util.List;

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

    public List<Movie> search(String s){

        String str = "select * from movies where mname like ? or lead like ? or genre like ?";

        return template.query(str, new MovieRowMapper(), "%" + s + "%", "%" + s + "%", "%" + s + "%");
    }

    public List<Movie> filterByGenre(String genre){

        String str = "select * from movies where genre = ?";

        return template.query(str, new MovieRowMapper(), genre);
    }
}
