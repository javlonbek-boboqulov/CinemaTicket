package com.javlon.cinema;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/** Coordinates seat reservations, booking records, and cancellations. */
public final class BookingService {
    private final CinemaHall hall;
    private final Movie movie;
    private final List<Booking> bookings = new ArrayList<>();
    public BookingService(CinemaHall hall, Movie movie) { this.hall = hall; this.movie = movie; }

    public Booking book(String customerName, int row, int seatNumber) {
        if (customerName == null || customerName.isBlank()) throw new IllegalArgumentException("Customer name cannot be empty.");
        Seat seat = hall.getSeat(row, seatNumber);
        if (seat == null) throw new IllegalArgumentException("Seat position does not exist.");
        if (!seat.book()) throw new IllegalStateException("This seat is already booked.");
        Booking booking = new Booking(customerName, movie, row, seatNumber);
        bookings.add(booking);
        return booking;
    }
    public boolean cancel(String bookingId) {
        Optional<Booking> found = findById(bookingId);
        if (found.isEmpty() || found.get().getStatus() == Booking.Status.CANCELLED) return false;
        Booking booking = found.get();
        Seat seat = hall.getSeat(booking.getRow(), booking.getSeatNumber());
        if (seat == null || !seat.release()) return false;
        booking.cancel();
        return true;
    }
    public Optional<Booking> findById(String bookingId) {
        if (bookingId == null || bookingId.isBlank()) return Optional.empty();
        return bookings.stream().filter(b -> b.getBookingId().equalsIgnoreCase(bookingId.trim())).findFirst();
    }
    public List<Booking> getBookings() { return Collections.unmodifiableList(bookings); }
    public long countConfirmedBookings() {
        return bookings.stream().filter(b -> b.getStatus() == Booking.Status.CONFIRMED).count();
    }
}