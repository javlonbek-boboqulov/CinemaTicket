package com.javlon.cinema;

/** Owns the seat map and enforces valid seat positions. */
public final class CinemaHall {
    private final Seat[][] seats;
    public CinemaHall(int rowCount, int seatsPerRow) {
        if (rowCount < 1 || seatsPerRow < 1) throw new IllegalArgumentException("Hall dimensions must be positive.");
        seats = new Seat[rowCount][seatsPerRow];
        for (int row = 0; row < rowCount; row++)
            for (int col = 0; col < seatsPerRow; col++) seats[row][col] = new Seat(row + 1, col + 1);
    }
    public int getRowCount() { return seats.length; }
    public int getSeatsPerRow() { return seats[0].length; }
    public boolean isValidPosition(int row, int number) {
        return row >= 1 && row <= getRowCount() && number >= 1 && number <= getSeatsPerRow();
    }
    public Seat getSeat(int row, int number) {
        if (!isValidPosition(row, number)) return null;
        return seats[row - 1][number - 1];
    }
    public int countBookedSeats() {
        int count = 0;
        for (Seat[] row : seats) for (Seat seat : row) if (seat.isBooked()) count++;
        return count;
    }
    public int countAvailableSeats() { return getRowCount() * getSeatsPerRow() - countBookedSeats(); }
    public void display() {
        System.out.println("\n                    SCREEN");
        System.out.println("================================================");
        for (Seat[] row : seats) {
            for (Seat seat : row) System.out.printf("%-6s", seat.getSymbol());
            System.out.println();
        }
        System.out.println("\n[ X ] = booked | Number = available seat");
    }
}