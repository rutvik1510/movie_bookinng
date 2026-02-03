package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Booking {
    private String bookingId;
    private Customer customer;
    private Show show;
    private List<Integer> bookedSeats;
    private double totalAmount;
    private LocalDateTime bookingTime;
    private BookingStatus status;

    public enum BookingStatus {
        CONFIRMED, CANCELLED
    }

    public Booking(String bookingId, Customer customer, Show show, List<Integer> bookedSeats) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.bookedSeats = bookedSeats;
        this.totalAmount = bookedSeats.size() * show.getMovie().getTicketPrice();
        this.bookingTime = LocalDateTime.now();
        this.status = BookingStatus.CONFIRMED;
    }

    // Getters
    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Show getShow() {
        return show;
    }

    public List<Integer> getBookedSeats() {
        return bookedSeats;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public BookingStatus getStatus() {
        return status;
    }


    public void cancelBooking() {
        this.status = BookingStatus.CANCELLED;
        // Release seats
        for (int seat : bookedSeats) {
            show.cancelSeat(seat);
        }
    }

    public void printTicket() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║              🎬 SANDHYA THEATRE - TICKET 🎬               ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.printf("║ Booking ID    : %-40s ║%n", bookingId);
        System.out.printf("║ Movie         : %-40s ║%n", show.getMovie().getTitle());
        System.out.printf("║ Show Time     : %-40s ║%n", show.getShowTime().format(dateFormatter));
        System.out.printf("║ Customer      : %-40s ║%n", customer.getName());
        System.out.printf("║ Seats         : %-40s ║%n", bookedSeats.toString());
        System.out.printf("║ Total Amount  : ₹%-39.2f ║%n", totalAmount);
        System.out.printf("║ Status        : %-40s ║%n", status);
        System.out.printf("║ Booked On     : %-40s ║%n", bookingTime.format(dateFormatter));
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║           Thank you for choosing Sandhya Theatre!        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", movie='" + show.getMovie().getTitle() + '\'' +
                ", seats=" + bookedSeats +
                ", amount=₹" + totalAmount +
                ", status=" + status +
                ", bookedOn=" + bookingTime.format(formatter) +
                '}';
    }
}
