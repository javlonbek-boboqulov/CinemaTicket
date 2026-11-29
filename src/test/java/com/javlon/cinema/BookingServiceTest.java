package com.javlon.cinema;

import java.math.BigDecimal;

/** Lightweight dependency-free tests. Run with assertions enabled. */
public final class BookingServiceTest {
    private static int passed;
    public static void main(String[] args) {
        testBookingMarksSeatUnavailable();
        testDuplicateBookingIsRejected();
        testCancellationReleasesSeat();
        testUnknownBookingCannotBeCancelled();
        testInvalidSeatIsRejected();
        System.out.println("All " + passed + " tests passed.");
    }
    private static void testBookingMarksSeatUnavailable() {
        CinemaHall hall = new CinemaHall(2, 2);
        Booking booking = service(hall).book("Test User", 1, 1);
        check(hall.getSeat(1, 1).isBooked(), "Seat should be booked.");
        check(booking.getStatus() == Booking.Status.CONFIRMED, "Booking should be confirmed.");
    }
    private static void testDuplicateBookingIsRejected() {
        BookingService service = service(new CinemaHall(2, 2));
        service.book("First User", 1, 1);
        expectThrows(IllegalStateException.class, () -> service.book("Second User", 1, 1));
    }
    private static void testCancellationReleasesSeat() {
        CinemaHall hall = new CinemaHall(2, 2);
        BookingService service = service(hall);
        Booking booking = service.book("Test User", 1, 2);
        check(service.cancel(booking.getBookingId()), "Cancellation should succeed.");
        check(!hall.getSeat(1, 2).isBooked(), "Cancelled seat should be available.");
        check(booking.getStatus() == Booking.Status.CANCELLED, "Status should be cancelled.");
        check(!service.cancel(booking.getBookingId()), "Second cancellation should fail.");
    }
    private static void testUnknownBookingCannotBeCancelled() {
        check(!service(new CinemaHall(2, 2)).cancel("UNKNOWN1"), "Unknown booking should not be cancelled.");
    }
    private static void testInvalidSeatIsRejected() {
        expectThrows(IllegalArgumentException.class, () -> service(new CinemaHall(2, 2)).book("Test User", 9, 9));
    }
    private static BookingService service(CinemaHall hall) {
        return new BookingService(hall, new Movie("Test Movie", 90, new BigDecimal("30000")));
    }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        passed++;
    }
    private static void expectThrows(Class<? extends Throwable> expected, Runnable action) {
        try { action.run(); }
        catch (Throwable actual) {
            if (expected.isInstance(actual)) { passed++; return; }
            throw new AssertionError("Expected " + expected.getSimpleName()
                    + " but got " + actual.getClass().getSimpleName(), actual);
        }
        throw new AssertionError("Expected " + expected.getSimpleName() + " but nothing was thrown.");
    }
}