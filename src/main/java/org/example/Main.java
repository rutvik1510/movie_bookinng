package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Theatre sandhyaTheatre;
    private static Scanner scanner;

    public static void main(String[] args) {
        // Initialize Sandhya Theatre
        sandhyaTheatre = new Theatre("Sandhya", "City Center, Main Road", 50);
        scanner = new Scanner(System.in);


        initializeSampleData();


        runApplication();
    }

    private static void initializeSampleData() {
        // Add Movies
        Movie movie1 = new Movie("M001", "Avengers: Endgame", "Action/Sci-Fi", 181, 250.0);
        Movie movie2 = new Movie("M002", "The Dark Knight", "Action/Drama", 152, 200.0);
        Movie movie3 = new Movie("M003", "Inception", "Sci-Fi/Thriller", 148, 220.0);

        sandhyaTheatre.addMovie(movie1);
        sandhyaTheatre.addMovie(movie2);
        sandhyaTheatre.addMovie(movie3);

        // Add Shows
        Show show1 = new Show("S001", movie1, LocalDateTime.now().plusHours(2), 50);
        Show show2 = new Show("S002", movie1, LocalDateTime.now().plusHours(5), 50);
        Show show3 = new Show("S003", movie2, LocalDateTime.now().plusHours(3), 50);
        Show show4 = new Show("S004", movie3, LocalDateTime.now().plusHours(4), 50);

        sandhyaTheatre.addShow(show1);
        sandhyaTheatre.addShow(show2);
        sandhyaTheatre.addShow(show3);
        sandhyaTheatre.addShow(show4);

        // Add Sample Customers
        Customer customer1 = new Customer("C001", "Rahul Sharma", "rahul@email.com", "9876543210");
        Customer customer2 = new Customer("C002", "Priya Patel", "priya@email.com", "9876543211");

        sandhyaTheatre.registerCustomer(customer1);
        sandhyaTheatre.registerCustomer(customer2);

        System.out.println("\n✅ Sample data initialized successfully!\n");
    }

    private static void runApplication() {
        boolean running = true;

        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1 -> viewMovies();
                case 2 -> viewShows();
                case 3 -> viewShowSeats();
                case 4 -> bookTickets();
                case 5 -> cancelBooking();
                case 6 -> viewBookingDetails();
                case 7 -> registerCustomer();
                case 8 -> viewCustomerBookings();
                case 9 -> {
                    System.out.println("\nThank you for using Sandhya Theatre Booking System!");
                    System.out.println("Goodbye! 🎬");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║         🎬 SANDHYA THEATRE - BOOKING SYSTEM 🎬           ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. View All Movies                                      ║");
        System.out.println("║  2. View All Shows                                       ║");
        System.out.println("║  3. View Seat Availability for a Show                    ║");
        System.out.println("║  4. Book Tickets                                         ║");
        System.out.println("║  5. Cancel Booking                                       ║");
        System.out.println("║  6. View Booking Details                                 ║");
        System.out.println("║  7. Register New Customer                                ║");
        System.out.println("║  8. View Customer Booking History                        ║");
        System.out.println("║  9. Exit                                                 ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    private static void viewMovies() {
        sandhyaTheatre.displayAllMovies();
    }

    private static void viewShows() {
        sandhyaTheatre.displayAllShows();
    }

    private static void viewShowSeats() {
        sandhyaTheatre.displayAllShows();
        String showId = getStringInput("\nEnter Show ID to view seats: ");
        Show show = sandhyaTheatre.findShowById(showId);
        if (show != null) {
            System.out.println("\nShow: " + show.getMovie().getTitle());
            show.displayAvailableSeats();
        } else {
            System.out.println("Show not found!");
        }
    }

    private static void bookTickets() {
        // Show available shows
        sandhyaTheatre.displayAllShows();

        // Get customer ID
        String customerId = getStringInput("\nEnter Customer ID (or 'new' to register): ");
        if (customerId.equalsIgnoreCase("new")) {
            registerCustomer();
            customerId = getStringInput("Enter your new Customer ID: ");
        }

        Customer customer = sandhyaTheatre.findCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found! Please register first.");
            return;
        }

        // Get show selection
        String showId = getStringInput("Enter Show ID: ");
        Show show = sandhyaTheatre.findShowById(showId);
        if (show == null) {
            System.out.println("Show not found!");
            return;
        }

        // Display seats
        show.displayAvailableSeats();

        // Get seat selection
        int numSeats = getIntInput("How many seats do you want to book? ");
        List<Integer> selectedSeats = new ArrayList<>();

        for (int i = 1; i <= numSeats; i++) {
            int seatNum = getIntInput("Enter seat number " + i + ": ");
            if (show.isSeatAvailable(seatNum)) {
                selectedSeats.add(seatNum);
            } else {
                System.out.println("Seat " + seatNum + " is not available. Please choose another.");
                i--;
            }
        }

        // Confirm booking
        double totalAmount = selectedSeats.size() * show.getMovie().getTicketPrice();
        System.out.println("\n--- Booking Summary ---");
        System.out.println("Movie: " + show.getMovie().getTitle());
        System.out.println("Seats: " + selectedSeats);
        System.out.println("Total Amount: ₹" + totalAmount);

        String confirm = getStringInput("Confirm booking? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            sandhyaTheatre.bookTickets(customerId, showId, selectedSeats);
        } else {
            System.out.println("Booking cancelled by user.");
        }
    }

    private static void cancelBooking() {
        String bookingId = getStringInput("Enter Booking ID to cancel: ");
        sandhyaTheatre.cancelBooking(bookingId);
    }

    private static void viewBookingDetails() {
        String bookingId = getStringInput("Enter Booking ID: ");
        Booking booking = sandhyaTheatre.findBookingById(bookingId);
        if (booking != null) {
            booking.printTicket();
        } else {
            System.out.println("Booking not found!");
        }
    }

    private static void registerCustomer() {
        System.out.println("\n--- Register New Customer ---");
        String customerId = getStringInput("Enter Customer ID: ");

        if (sandhyaTheatre.findCustomerById(customerId) != null) {
            System.out.println("Customer ID already exists!");
            return;
        }

        String name = getStringInput("Enter Name: ");
        String email = getStringInput("Enter Email: ");
        String phone = getStringInput("Enter Phone: ");

        Customer customer = new Customer(customerId, name, email, phone);
        sandhyaTheatre.registerCustomer(customer);
        System.out.println("✅ Registration successful!");
    }

    private static void viewCustomerBookings() {
        String customerId = getStringInput("Enter Customer ID: ");
        Customer customer = sandhyaTheatre.findCustomerById(customerId);
        if (customer != null) {
            customer.displayBookingHistory();
        } else {
            System.out.println("Customer not found!");
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}