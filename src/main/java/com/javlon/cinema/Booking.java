package com.javlon.cinema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/** A booking record. Its identity and purchase details cannot be changed. */
public final class Booking {
    public enum Status { CONFIRMED, CANCELLED }
    private final String bookingId;
    private final String customerName;
    private final Movie movie;
    private final int row;
    private final int seatNumber;
    private final BigDecimal price;
    private final LocalDateTime createdAt;
    private Status status;

    public Booking(String customerName, Movie movie, int row, int seatNumber) {
        if (customerName == null || customerName.isBlank()) throw new IllegalArgumentException("Customer name cannot be empty.");
        this.bookingId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.customerName = customerName.trim();
        this.movie = movie;
        this.row = row;
        this.seatNumber = seatNumber;
        this.price = movie.getTicketPrice();
        this.createdAt = LocalDateTime.now();
        this.status = Status.CONFIRMED;
    }
    public String getBookingId() { return bookingId; }
    public String getCustomerName() { return customerName; }
    public Movie getMovie() { return movie; }
    public int getRow() { return row; }
    public int getSeatNumber() { return seatNumber; }
    public BigDecimal getPrice() { return price; }
    public Status getStatus() { return status; }
    public void cancel() { status = Status.CANCELLED; }
    public String receipt() {
        return """
                ----------------------------------------
                         CINEMA TICKET RECEIPT
                ----------------------------------------
                Booking ID : %s
                Customer   : %s
                Movie      : %s
                Seat       : Row %d, Seat %d
                Price      : %s UZS
                Booked at  : %s
                Status     : %s
                ----------------------------------------
                """.formatted(bookingId, customerName, movie.getTitle(), row, seatNumber,
                price.toPlainString(), createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")), status);
    }
}