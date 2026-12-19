package com.airport;

public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport();
        
        // Создание самолетов 
        airport.addAircraft(new PassengerPlane("SU1001", 180, 45.5, 8.2, true));
        airport.addAircraft(new PassengerPlane("SU1002", 150, 40.0, 7.5, false));
        airport.addAircraft(new PassengerPlane("AF3001", 200, 48.0, 8.8, true));
        airport.addAircraft(new PassengerPlane("BA2001", 170, 42.0, 7.8, true));
        
        airport.addAircraft(new CargoPlane("CA2001", 3, 60.0, 12.5, 50.0));
        airport.addAircraft(new CargoPlane("CA2002", 2, 55.0, 11.0, 35.0));
        airport.addAircraft(new CargoPlane("LH4001", 4, 65.0, 13.0, 60.0));
        
        airport.addAircraft(new PrivateJet("PJ3001", 8, 25.0, 5.0, "Иванов А.С."));
        airport.addAircraft(new PrivateJet("PJ3002", 6, 22.0, 4.5, "Петров В.И."));
        airport.addAircraft(new PrivateJet("PJ3003", 10, 28.0, 5.5, "Сидоров М.П."));
        
        System.out.println("СИСТЕМА УЧЕТА САМОЛЕТОВ В АЭРОПОРТУ\n");
        
        // 1. Вывод информации о всех самолетах
        System.out.println("1. ВСЕ САМОЛЕТЫ В АЭРОПОРТУ:");
        System.out.println("Всего самолетов: " + airport.getAircraftCount());
        for (Aircraft aircraft : airport.getAllAircrafts()) {
            System.out.println(" - " + aircraft);
            System.out.println("   Расход топлива: " + aircraft.calculateFuelConsumption() + " т/ч");
        }
        
        // 2. Расчет расхода топлива
        System.out.println("\n2. РАСХОД ТОПЛИВА:");
        System.out.printf("Общий расход топлива всеми самолетами: %.2f т/ч\n", 
                         airport.calculateTotalFuelConsumption());
        
        // 3. Самолеты с количеством пассажиров меньше заданного
        int maxPassengers = 100;
        System.out.println("\n3. САМОЛЕТЫ С КОЛИЧЕСТВОМ ПАССАЖИРОВ МЕНЕЕ " + maxPassengers + ":");
        for (Aircraft aircraft : airport.findAircraftsWithPassengersLessThan(maxPassengers)) {
            System.out.println(" - " + aircraft);
        }
        
        // 4. Самолеты, название которых начинается с заданной буквы
        char searchLetter = 'S';
        System.out.println("\n4. САМОЛЕТЫ, НОМЕР РЕЙСА КОТОРЫХ НАЧИНАЕТСЯ С '" + searchLetter + "':");
        for (Aircraft aircraft : airport.findAircraftsByFlightNumberStartingWith(searchLetter)) {
            System.out.println(" - " + aircraft);
        }
        
        // Дополнительная статистика
        System.out.println("\n5. СТАТИСТИКА:");
        int totalPassengers = 0;
        int cargoPlanesCount = 0;
        int privateJetsCount = 0;
        
        for (Aircraft aircraft : airport.getAllAircrafts()) {
            totalPassengers += aircraft.getPassengerCount();
            if (aircraft instanceof CargoPlane) cargoPlanesCount++;
            if (aircraft instanceof PrivateJet) privateJetsCount++;
        }
        
        System.out.println("Общее количество пассажиров: " + totalPassengers);
        System.out.println("Количество грузовых самолетов: " + cargoPlanesCount);
        System.out.println("Количество частных самолетов: " + privateJetsCount);
    }
}