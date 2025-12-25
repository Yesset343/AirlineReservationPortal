package com.airline;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AirlinePortal {
    private List<Flight> flights = new ArrayList<>();
    private List<Passenger> passengers = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addFlight(Flight flight) { flights.add(flight); }
    public void addPassenger(Passenger passenger) { passengers.add(passenger); }
    public void addBooking(Booking booking) { bookings.add(booking); }

    public List<Flight> searchFlightsByOrigin(String origin) {
        return flights.stream()
                .filter(f -> f.getOrigin().equalsIgnoreCase(origin))
                .collect(Collectors.toList());
    }

    public List<Flight> sortFlightsByDestination() {
        return flights.stream()
                .sorted(Comparator.comparing(Flight::getDestination))
                .collect(Collectors.toList());
    }
}

