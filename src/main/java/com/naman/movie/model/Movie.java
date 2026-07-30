package com.naman.movie.model;

import java.time.LocalDate;

public class Movie {

    private String mname;
    private String lead;
    private int runtime;
    private LocalDate release;
    private String genre;
    private Integer id;
    private String poster;

    public Movie(String mname, String lead, int runtime, LocalDate release, String genre, Integer id, String poster){
        this.mname = mname;
        this.lead = lead;
        this.runtime = runtime;
        this.release = release;
        this.genre = genre;
        this.id = id;
        this.poster = poster;
    }

    public String getMname(){
        return this.mname;
    }

    public String getLead(){
        return this.lead;
    }

    public int getRuntime(){
        return this.runtime;
    }

    public LocalDate getRelease(){
        return this.release;
    }

    public String getGenre(){
        return this.genre;
    }

    public Integer getId(){
        return this.id;
    }

    public String getPoster(){
        return this.poster;
    }

}
