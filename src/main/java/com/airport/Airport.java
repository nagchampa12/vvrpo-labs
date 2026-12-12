package com.airport;

import java.util.ArrayList;
import java.util.List;

public class Airport {
    private List<Aircraft> aircrafts;
    
    public Airport() {
        this.aircrafts = new ArrayList<>();
    }
    
    public void addAircraft(Aircraft aircraft) {
        aircrafts.add(aircraft);
    }
    
    public List<Aircraft> getAllAircrafts() {
        return new ArrayList<>(aircrafts);
    }
    
    public List<Aircraft> findAircraftsWithPassengersLessThan(int maxPassengers) {
        List<Aircraft> result = new ArrayList<>();
        for (Aircraft aircraft : aircrafts) {
            if (aircraft.getPassengerCount() < maxPassengers) {
                result.add(aircraft);
            }
        }
        return result;
    }
    
    public List<Aircraft> findAircraftsByFlightNumberStartingWith(char letter) {
        List<Aircraft> result = new ArrayList<>();
        for (Aircraft aircraft : aircrafts) {
            if (!aircraft.getFlightNumber().isEmpty() && 
                aircraft.getFlightNumber().toUpperCase().charAt(0) == Character.toUpperCase(letter)) {
                result.add(aircraft);
            }
        }
        return result;
    }
    
    public double calculateTotalFuelConsumption() {
        double total = 0.0;
        for (Aircraft aircraft : aircrafts) {
            total += aircraft.calculateFuelConsumption();
        }
        return total;
    }
    
    public int getAircraftCount() {
        return aircrafts.size();
    }
}