package com.flightbookingSystem;

public class Flight {
    private String FlightNo;
    private String source;
    private String destination;
    private double price;

    public Flight(String flightNo, String source, String destination, double price) {
        this.FlightNo = flightNo;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    public String getflightNo() {
        return FlightNo;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public double getPrice() {
        return price;
    }
}
