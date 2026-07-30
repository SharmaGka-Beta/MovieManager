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
        
        String str = "insert into movies (mname, lead, runtime, release_date, genre, poster) values (?, ?, ?, ?, ?, ?)";

        template.update(str, movie.getMname(), movie.getLead(), movie.getRuntime(), movie.getRelease(), movie.getGenre(), movie.getPoster());

    }

    public List<Movie> returnAll(){
        return template.query("select * from movies", new MovieRowMapper());
    }

    public List<Movie> search(String s, Integer year){

        String str = """
                        select * 
                        from movies 
                        where mname like ? 
                            or lead like ? 
                            or genre like ?
                        """;
        if (year != null){
            str += " or year(release_date) = ?";
        }          
        
        str += """
                        order by
                            case
                                when mname like ? then 1
                                when lead like ? then 2
                                when genre like ? then 3
                                else 4
                            end
                    """;

        if (year != null){
            return template.query(str, new MovieRowMapper(), "%" + s + "%", "%" + s + "%", "%" + s + "%", year, "%" + s + "%", "%" + s + "%", "%" + s + "%");
        }
        return template.query(str, new MovieRowMapper(), "%" + s + "%", "%" + s + "%", "%" + s + "%", "%" + s + "%", "%" + s + "%", "%" + s + "%");
    }

    public List<Movie> filterByGenre(String genre){

        String str = "select * from movies where genre = ?";

        return template.query(str, new MovieRowMapper(), genre);
    }

    public List<Movie> searchById(int id){
        return template.query("select * from movies where id = ?", new MovieRowMapper(), id);
    }

    public void deleteById(int id){

        String str = "delete from movies where id = ?";

        template.update(str, id);
    }
    public void updateMovie(Movie movie, int id){

        String str = "update movies set mname = ?, lead = ?, runtime = ?, release_date = ?, genre = ?, poster = ? where id = ?";

        template.update(str, movie.getMname(), movie.getLead(), movie.getRuntime(), movie.getRelease(), movie.getGenre(), movie.getPoster(), id);
    }

    public List<String> getGenres(){
        
        String str = "select distinct genre from movies order by genre";

        return template.queryForList(str, String.class);
    }
}
