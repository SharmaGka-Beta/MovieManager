package com.naman.movie.model;

import java.time.LocalDate;

public class Movie {

    private String mname;
    private String lead;
    private int runtime;
    private LocalDate release;
    private String genre;
    private int id;

    public Movie(String mname, String lead, int runtime, LocalDate release, String genre, int id){
        this.mname = mname;
        this.lead = lead;
        this.runtime = runtime;
        this.release = release;
        this.genre = genre;
        this.id = id;
    }

    public String getName(){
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

    public int getId(){
        return this.id;
    }

}
