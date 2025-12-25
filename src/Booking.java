package com.airline;

import java.util.Objects;

public class Booking {
    private Flight flight;
    private Passenger passenger;
    private String bookingID;

    public Booking(String bookingID, Flight flight, Passenger passenger) {
        this.bookingID = bookingID;
        this.flight = flight;
        this.passenger = passenger;
    }

    public Flight getFlight() { return flight; }
    public Passenger getPassenger() { return passenger; }
    public String getBookingID() { return bookingID; }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingID='" + bookingID + '\'' +
                ", flight=" + flight +
                ", passenger=" + passenger +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Booking)) return false;
        Booking booking = (Booking) o;
        return bookingID.equals(booking.bookingID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingID);
    }
}

