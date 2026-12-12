package com.airport;

public class PrivateJet extends Aircraft {
    private String owner;
    
    public PrivateJet(String flightNumber, int passengerCount, double fuelAmount, 
                     double fuelConsumption, String owner) {
        super(flightNumber, passengerCount, fuelAmount, fuelConsumption);
        this.owner = owner;
    }
    
    public String getOwner() {
        return owner;
    }
    
    @Override
    public double calculateFuelConsumption() {
        return fuelConsumption * 0.8;
    }
    
    @Override
    public String toString() {
        return String.format("Частный самолет - %s, Владелец: %s", 
                           super.toString(), owner);
    }
}