package com.javlon.cinema;

import java.math.BigDecimal;
import java.util.Scanner;

/** Console user interface. Business rules are kept in BookingService. */
public final class CinemaTicketApp {
    private final Scanner scanner;
    private final CinemaHall hall;
    private final BookingService bookingService;
    private final Movie movie;

    public CinemaTicketApp(Scanner scanner) {
        this.scanner = scanner;
        this.movie = new Movie("The Java Adventure", 125, new BigDecimal("45000"));
        this.hall = new CinemaHall(5, 5);
        this.bookingService = new BookingService(hall, movie);
    }
    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            int option = readInt("Choose an option: ");
            switch (option) {
                case 1 -> hall.display();
                case 2 -> bookSeat();
                case 3 -> cancelBooking();
                case 4 -> showBookings();
                case 5 -> showStatistics();
                case 6 -> { System.out.println("Thanks for visiting. See you next time!"); running = false; }
                default -> System.out.println("Choose a number between 1 and 6.");
            }
        }
    }
    private void printMenu() {
        System.out.printf("""
                
                =========================================
                      CINEMA TICKET BOOKING SYSTEM
                =========================================
                Movie: %s
                Duration: %d minutes | Ticket: %s UZS
                -----------------------------------------
                1. View seats
                2. Book a ticket
                3. Cancel a booking
                4. View booking records
                5. View hall statistics
                6. Exit
                """, movie.getTitle(), movie.getDurationMinutes(), movie.getTicketPrice());
    }
    private void bookSeat() {
        hall.display();
        String customer = readText("Customer name: ");
        int row = readInt("Row: ");
        int seat = readInt("Seat number: ");
        try {
            Booking booking = bookingService.book(customer, row, seat);
            System.out.println("\nBooking completed successfully!");
            System.out.println(booking.receipt());
        } catch (IllegalArgumentException | IllegalStateException exception) {
            System.out.println("Booking failed: " + exception.getMessage());
        }
    }
    private void cancelBooking() {
        String id = readText("Enter booking ID: ");
        System.out.println(bookingService.cancel(id)
                ? "Booking cancelled. The seat is available again."
                : "Booking not found or already cancelled.");
    }
    private void showBookings() {
        if (bookingService.getBookings().isEmpty()) {
            System.out.println("There are no booking records yet.");
            return;
        }
        for (Booking booking : bookingService.getBookings()) {
            System.out.printf("%s | %s | %s | R%d-S%d | %s UZS | %s%n",
                    booking.getBookingId(), booking.getCustomerName(), booking.getMovie().getTitle(),
                    booking.getRow(), booking.getSeatNumber(), booking.getPrice(), booking.getStatus());
        }
    }
    private void showStatistics() {
        System.out.println("Total seats: " + hall.getRowCount() * hall.getSeatsPerRow());
        System.out.println("Available seats: " + hall.countAvailableSeats());
        System.out.println("Booked seats: " + hall.countBookedSeats());
        System.out.println("Confirmed bookings: " + bookingService.countConfirmedBookings());
    }
    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException exception) { System.out.println("Enter a valid whole number."); }
        }
    }
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) { new CinemaTicketApp(scanner).run(); }
    }
}