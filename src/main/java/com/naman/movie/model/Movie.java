package com.naman.movie.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Movie {

    private String name;
    private String lead;
    private LocalTime runtime;
    private LocalDate release;

    public Movie(String name, String lead, LocalTime runtime, LocalDate release){
        this.name = name;
        this.lead = lead;
        this.runtime = runtime;
        this.release = release;
    }

    public String getName(){
        return this.name;
    }

    public String getLead(){
        return this.lead;
    }

    public LocalTime getRuntime(){
        return this.runtime;
    }

    public LocalDate getRelease(){
        return this.release;
    }

}
