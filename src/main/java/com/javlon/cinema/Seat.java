package com.javlon.cinema;

/** A seat has a fixed position and can be reserved only once at a time. */
public final class Seat {
    private final int row;
    private final int number;
    private boolean booked;

    public Seat(int row, int number) {
        if (row < 1 || number < 1) throw new IllegalArgumentException("Row and seat number must be positive.");
        this.row = row;
        this.number = number;
    }
    public int getRow() { return row; }
    public int getNumber() { return number; }
    public boolean isBooked() { return booked; }
    public boolean book() { if (booked) return false; booked = true; return true; }
    public boolean release() { if (!booked) return false; booked = false; return true; }
    public String getLabel() { return "R" + row + "-S" + number; }
    public String getSymbol() { return booked ? "[ X ]" : "[ " + number + " ]"; }
}