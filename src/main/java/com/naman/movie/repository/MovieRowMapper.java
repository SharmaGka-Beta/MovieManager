package com.naman.movie.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.naman.movie.model.Movie;

public class MovieRowMapper implements RowMapper<Movie>{
    
    public Movie mapRow(ResultSet rs, int rowNum) throws SQLException{
        
        Movie movie = new Movie(rs.getString("mname"), 
                                rs.getString("lead"), 
                                rs.getInt("runtime"), 
                                rs.getDate("release_date").toLocalDate(), 
                                rs.getString("genre"), 
                                rs.getInt("id"),
                                rs.getString("poster"));

        return movie;
    }
}
