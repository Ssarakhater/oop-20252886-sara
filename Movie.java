/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication47;

/**
 *
 * @author sara khater
 */
public class Movie {

    private String movieTitle;
    private String director;
    private double rating;

    public Movie() {
        movieTitle = "Unknown";
        director = "Unknown";
        rating = 0;
    }

    public Movie(String title, String d, double r) {
        movieTitle = title;
        director = d;
        rating = r;
    }

    public void updateRating(double newRating) {
        rating = newRating;
    }

    public boolean isRecommended() {
        return rating >= 7.5;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getDirector() {
        return director;
    }

    public double getRating() {
        return rating;
    }
}
    

