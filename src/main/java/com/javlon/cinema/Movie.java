package com.javlon.cinema;

import java.math.BigDecimal;
import java.util.Objects;

/** Immutable information about a movie. */
public final class Movie {
    private final String title;
    private final int durationMinutes;
    private final BigDecimal ticketPrice;

    public Movie(String title, int durationMinutes, BigDecimal ticketPrice) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Movie title cannot be empty.");
        if (durationMinutes <= 0) throw new IllegalArgumentException("Duration must be positive.");
        if (ticketPrice == null || ticketPrice.signum() <= 0) throw new IllegalArgumentException("Ticket price must be positive.");
        this.title = title.trim();
        this.durationMinutes = durationMinutes;
        this.ticketPrice = ticketPrice;
    }
    public String getTitle() { return title; }
    public int getDurationMinutes() { return durationMinutes; }
    public BigDecimal getTicketPrice() { return ticketPrice; }
    @Override public String toString() { return title + " (" + durationMinutes + " min) - " + ticketPrice + " UZS"; }
    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Movie movie)) return false;
        return durationMinutes == movie.durationMinutes && title.equals(movie.title)
                && ticketPrice.compareTo(movie.ticketPrice) == 0;
    }
    @Override public int hashCode() { return Objects.hash(title, durationMinutes, ticketPrice.stripTrailingZeros()); }
}