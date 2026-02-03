package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Theatre {
    private String name;
    private String location;
    private int seatingCapacity;
    private List<Movie> movies;
    private List<Show> shows;
    private Map<String, Customer> customers; // customerId -> Customer
    private Map<String, Booking> bookings;   // bookingId -> Booking
    private int bookingCounter;

    public Theatre(String name, String location, int seatingCapacity) {
        this.name = name;
        this.location = location;
        this.seatingCapacity = seatingCapacity;
        this.movies = new ArrayList<>();
        this.shows = new ArrayList<>();
        this.customers = new HashMap<>();
        this.bookings = new HashMap<>();
        this.bookingCounter = 1000;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public List<Show> getShows() {
        return shows;
    }

    // Movie Management
    public void addMovie(Movie movie) {
        movies.add(movie);
        System.out.println("Movie added: " + movie.getTitle());
    }

    public void removeMovie(String movieId) {
        movies.removeIf(movie -> movie.getMovieId().equals(movieId));
        System.out.println("Movie removed with ID: " + movieId);
    }

    public Movie findMovieById(String movieId) {
        return movies.stream()
                .filter(movie -> movie.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    public void displayAllMovies() {
        System.out.println("\n=== Movies at " + name + " Theatre ===");
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }
        for (Movie movie : movies) {
            System.out.println(movie);
        }
    }

    // Show Management
    public void addShow(Show show) {
        shows.add(show);
        System.out.println("Show added: " + show);
    }

    public Show findShowById(String showId) {
        return shows.stream()
                .filter(show -> show.getShowId().equals(showId))
                .findFirst()
                .orElse(null);
    }

    public void displayAllShows() {
        System.out.println("\n=== Shows at " + name + " Theatre ===");
        if (shows.isEmpty()) {
            System.out.println("No shows available.");
            return;
        }
        for (Show show : shows) {
            System.out.println(show);
        }
    }

    public List<Show> getShowsForMovie(String movieId) {
        return shows.stream()
                .filter(show -> show.getMovie().getMovieId().equals(movieId))
                .toList();
    }

    // Customer Management
    public void registerCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
        System.out.println("Customer registered: " + customer.getName());
    }

    public Customer findCustomerById(String customerId) {
        return customers.get(customerId);
    }

    public void displayAllCustomers() {
        System.out.println("\n=== Registered Customers ===");
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (Customer customer : customers.values()) {
            System.out.println(customer);
        }
    }

    // Booking Management
    public Booking bookTickets(String customerId, String showId, List<Integer> seatNumbers) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Error: Customer not found!");
            return null;
        }

        Show show = findShowById(showId);
        if (show == null) {
            System.out.println("Error: Show not found!");
            return null;
        }

        // Check seat availability
        for (int seat : seatNumbers) {
            if (!show.isSeatAvailable(seat)) {
                System.out.println("Error: Seat " + seat + " is not available!");
                return null;
            }
        }

        // Book all seats
        for (int seat : seatNumbers) {
            show.bookSeat(seat);
        }

        // Create booking
        String bookingId = "BK" + (++bookingCounter);
        Booking booking = new Booking(bookingId, customer, show, seatNumbers);
        bookings.put(bookingId, booking);
        customer.addBooking(booking);

        System.out.println("\n✅ Booking successful!");
        booking.printTicket();
        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            System.out.println("Error: Booking not found!");
            return false;
        }

        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            System.out.println("Booking is already cancelled!");
            return false;
        }

        booking.cancelBooking();
        System.out.println("✅ Booking " + bookingId + " has been cancelled successfully!");
        return true;
    }

    public Booking findBookingById(String bookingId) {
        return bookings.get(bookingId);
    }

    public void displayAllBookings() {
        System.out.println("\n=== All Bookings at " + name + " Theatre ===");
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking booking : bookings.values()) {
            System.out.println(booking);
        }
    }

    @Override
    public String toString() {
        return "Theatre{" +
                "name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", seatingCapacity=" + seatingCapacity +
                ", moviesCount=" + movies.size() +
                ", showsCount=" + shows.size() +
                '}';
    }
}
