package com.airline;

public class Main {
    public static void main(String[] args) {
        AirlinePortal portal = new AirlinePortal();

        // Добавляем рейсы
        Flight f1 = new Flight("AI101", "Moscow", "New York", 200);
        Flight f2 = new Flight("AI102", "London", "Paris", 150);
        portal.addFlight(f1);
        portal.addFlight(f2);

        // Добавляем пассажиров
        Passenger p1 = new Passenger("Ivan Ivanov", "P12345");
        Passenger p2 = new Passenger("Anna Petrova", "P54321");
        portal.addPassenger(p1);
        portal.addPassenger(p2);

        // Создаем бронирования
        Booking b1 = new Booking("B001", f1, p1);
        Booking b2 = new Booking("B002", f2, p2);
        portal.addBooking(b1);
        portal.addBooking(b2);

        // Поиск рейсов
        System.out.println("Flights from Moscow: " + portal.searchFlightsByOrigin("Moscow"));

        // Сортировка рейсов
        System.out.println("Flights sorted by destination: " + portal.sortFlightsByDestination());
    }
}

