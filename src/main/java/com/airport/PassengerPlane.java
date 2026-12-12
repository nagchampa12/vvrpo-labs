package com.airport;

public class PassengerPlane extends Aircraft {
    private boolean hasBusinessClass;
    
    public PassengerPlane(String flightNumber, int passengerCount, double fuelAmount, 
                         double fuelConsumption, boolean hasBusinessClass) {
        super(flightNumber, passengerCount, fuelAmount, fuelConsumption);
        this.hasBusinessClass = hasBusinessClass;
    }
    
    public boolean hasBusinessClass() {
        return hasBusinessClass;
    }
    
    @Override
    public double calculateFuelConsumption() {
        return hasBusinessClass ? fuelConsumption * 1.1 : fuelConsumption;
    }
    
    @Override
    public String toString() {
        return String.format("Пассажирский самолет - %s, Бизнес-класс: %s", 
                           super.toString(), hasBusinessClass ? "да" : "нет");
    }
}