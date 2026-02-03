package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

public class Show {
    private String showId;
    private Movie movie;
    private LocalDateTime showTime;
    private int totalSeats;
    private Map<Integer, Boolean> seatAvailability; // seat number -> isAvailable

    public Show(String showId, Movie movie, LocalDateTime showTime, int totalSeats) {
        this.showId = showId;
        this.movie = movie;
        this.showTime = showTime;
        this.totalSeats = totalSeats;
        this.seatAvailability = new HashMap<>();

        // Initialize all seats as available
        for (int i = 1; i <= totalSeats; i++) {
            seatAvailability.put(i, true);
        }
    }

    // Getters
    public String getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public Map<Integer, Boolean> getSeatAvailability() {
        return seatAvailability;
    }

    // Methods
    public boolean isSeatAvailable(int seatNumber) {
        if (seatNumber < 1 || seatNumber > totalSeats) {
            return false;
        }
        return seatAvailability.get(seatNumber);
    }

    public boolean bookSeat(int seatNumber) {
        if (isSeatAvailable(seatNumber)) {
            seatAvailability.put(seatNumber, false);
            return true;
        }
        return false;
    }

    public boolean cancelSeat(int seatNumber) {
        if (seatNumber >= 1 && seatNumber <= totalSeats && !seatAvailability.get(seatNumber)) {
            seatAvailability.put(seatNumber, true);
            return true;
        }
        return false;
    }

    public int getAvailableSeatsCount() {
        return (int) seatAvailability.values().stream().filter(available -> available).count();
    }

    public void displayAvailableSeats() {
        System.out.println("\nSeat Layout (O = Available, X = Booked):");
        System.out.println("=========================================");
        int seatsPerRow = 10;
        for (int i = 1; i <= totalSeats; i++) {
            System.out.printf("%3d:%s ", i, seatAvailability.get(i) ? "O" : "X");
            if (i % seatsPerRow == 0) {
                System.out.println();
            }
        }
        System.out.println("\n=========================================");
        System.out.println("Available seats: " + getAvailableSeatsCount() + "/" + totalSeats);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "Show{" +
                "showId='" + showId + '\'' +
                ", movie='" + movie.getTitle() + '\'' +
                ", showTime=" + showTime.format(formatter) +
                ", availableSeats=" + getAvailableSeatsCount() + "/" + totalSeats +
                '}';
    }
}
