package org.example;

public class Movie {
    private String movieId;
    private String title;
    private String genre;
    private int durationMinutes;
    private double ticketPrice;

    public Movie(String movieId, String title, String genre, int durationMinutes, double ticketPrice) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.ticketPrice = ticketPrice;
    }


    public String getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }


    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "movieId='" + movieId + '\'' +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", duration=" + durationMinutes + " mins" +
                ", ticketPrice=₹" + ticketPrice +
                '}';
    }
}
