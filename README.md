# Cinema Ticket Booking System

A Java 17+ console application demonstrating object-oriented design through a cinema reservation workflow.

## Features
- Display a 5 × 5 cinema hall and available seats
- Book a seat for a named customer
- Prevent duplicate bookings
- Generate a unique booking ID and printable ticket receipt
- Cancel a confirmed booking and release its seat
- View booking records and hall statistics
- Validate empty text and non-numeric menu input

## Design

| Class | Responsibility |
|---|---|
| `Movie` | Immutable movie and ticket-price details |
| `Seat` | Seat identity and availability state |
| `CinemaHall` | Seat map and hall statistics |
| `Booking` | Booking record, status, and receipt |
| `BookingService` | Booking, lookup, and cancellation rules |
| `CinemaTicketApp` | Console menu and user input |

## Java concepts
Encapsulation, constructors, immutable objects, enums, collections, Stream API, Optional, BigDecimal, LocalDateTime, exception handling, and input validation.

## Requirements
- JDK 17 or newer

## Run

```bash
javac -d out src/main/java/com/javlon/cinema/*.java
java -cp out com.javlon.cinema.CinemaTicketApp
```

## Tests

Compile application and tests:

```bash
javac -d out src/main/java/com/javlon/cinema/*.java src/test/java/com/javlon/cinema/*.java
java -ea -cp out com.javlon.cinema.BookingServiceTest
```

The dependency-free test suite covers booking, duplicate reservation prevention, cancellation, and invalid seat handling.

## Current limitations
- Data is stored in memory and cleared when the application exits.
- The demo uses one sample movie and one hall.
- No database, payment integration, or graphical interface yet.

## Roadmap
- Persist bookings to a file or relational database
- Add multiple movies and showtimes
- Add CI workflow
- Add a REST API or graphical interface

## Author
Javlonbek Boboqulov
