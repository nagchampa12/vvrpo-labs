package com.airport;

public class CargoPlane extends Aircraft {
    private double cargoWeight;
    
    public CargoPlane(String flightNumber, int passengerCount, double fuelAmount, 
                     double fuelConsumption, double cargoWeight) {
        super(flightNumber, passengerCount, fuelAmount, fuelConsumption);
        this.cargoWeight = cargoWeight;
    }
    
    public double getCargoWeight() {
        return cargoWeight;
    }
    
    @Override
    public double calculateFuelConsumption() {
        return fuelConsumption * (1 + cargoWeight / 100);
    }
    
    @Override
    public String toString() {
        return String.format("Грузовой самолет - %s, Груз: %.1fт", 
                           super.toString(), cargoWeight);
    }
}