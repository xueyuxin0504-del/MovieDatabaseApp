package com.example.moviedatabaseapp;

public class Movie {
    private String title;
    private int year;
    private String genre;
    private int posterResId;

    public Movie() {
        this.title = "Unknown Title";
        this.year = 0;
        this.genre = "Unknown Genre";
        this.posterResId = R.drawable.ic_movie_placeholder;
    }

    public Movie(String title, int year, String genre, int posterResId) {
        setTitle(title);
        setYear(year);
        setGenre(genre);
        setPosterResId(posterResId);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = "Unknown Title";
        } else {
            this.title = title.trim();
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1888 || year > 2100) {
            this.year = 0;
        } else {
            this.year = year;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            this.genre = "Unknown Genre";
        } else {
            this.genre = genre.trim();
        }
    }

    public int getPosterResId() {
        return posterResId;
    }

    public void setPosterResId(int posterResId) {
        if (posterResId == 0) {
            this.posterResId = R.drawable.ic_movie_placeholder;
        } else {
            this.posterResId = posterResId;
        }
    }
}