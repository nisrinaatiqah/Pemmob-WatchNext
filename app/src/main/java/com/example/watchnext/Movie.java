package com.example.watchnext;

public class Movie {
    private String title;
    private int imageRes;
    private String desc;
    private String rating;
    private String year;
    private String actors;
    private String trailerUrl;
    private String watchUrl;

    public Movie(String title, int imageRes, String desc, String rating,
                 String year, String actors, String trailerUrl, String watchUrl) {
        this.title = title;
        this.imageRes = imageRes;
        this.desc = desc;
        this.rating = rating;
        this.year = year;
        this.actors = actors;
        this.trailerUrl = trailerUrl;
        this.watchUrl = watchUrl;
    }

    public String getTitle() { return title; }
    public int getImageRes() { return imageRes; }
    public String getDesc() { return desc; }
    public String getRating() { return rating; }
    public String getYear() { return year; }
    public String getActors() { return actors; }
    public String getTrailerUrl() { return trailerUrl; }
    public String getWatchUrl() { return watchUrl; }
}
