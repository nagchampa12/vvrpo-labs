package com.airport;


public class Aircraft {
    /** Номер рейса */
    protected String flightNumber;
    
    /** Количество пассажиров */
    protected int passengerCount;
    
    /** Количество топлива в тоннах */
    protected double fuelAmount;
    
    /** Расход топлива (тонн/час) */
    protected double fuelConsumption;
    
    /**
     * Конструктор по умолчанию
     */
    public Aircraft() {
        this.flightNumber = "Unknown";
        this.passengerCount = 0;
        this.fuelAmount = 0.0;
        this.fuelConsumption = 0.0;
    }
    
    /**
     * Параметризованный конструктор
     * @param flightNumber номер рейса
     * @param passengerCount количество пассажиров
     * @param fuelAmount количество топлива
     * @param fuelConsumption расход топлива
     */
    public Aircraft(String flightNumber, int passengerCount, double fuelAmount, double fuelConsumption) {
        this.flightNumber = flightNumber;
        this.passengerCount = passengerCount;
        this.fuelAmount = fuelAmount;
        this.fuelConsumption = fuelConsumption;
    }
    
    /**
     * Расчет общего расхода топлива
     * @return общий расход топлива
     */
    public double calculateFuelConsumption() {
        return fuelConsumption;
    }
    
    /**
     * Получение номера рейса
     * @return номер рейса
     */
    public String getFlightNumber() {
        return flightNumber;
    }
    
    /**
     * Получение количества пассажиров
     * @return количество пассажиров
     */
    public int getPassengerCount() {
        return passengerCount;
    }
    
    /**
     * Получение количества топлива
     * @return количество топлива
     */
    public double getFuelAmount() {
        return fuelAmount;
    }
    
    /**
     * Получение расхода топлива
     * @return расход топлива
     */
    public double getFuelConsumption() {
        return fuelConsumption;
    }
    
    /**
     * Строковое представление объекта
     * @return строковое представление
     */
    @Override
    public String toString() {
        return String.format("Рейс: %s, Пассажиры: %d, Топливо: %.1fт, Расход: %.1fт/ч", 
                           flightNumber, passengerCount, fuelAmount, fuelConsumption);
    }
}