package com.bradley.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class BusCostStrategy implements TravelCostStrategy {

    @Override
    public double calculateCost(double distanceKm, String travelClass) {
        // travelClass here maps to Bus Type (Ordinary, AC, Volvo)
        double rate = switch (travelClass.toUpperCase()) { // treating class as type for Bus
            case "ORDINARY" -> 0.8;
            case "AC" -> 1.3;
            case "VOLVO" -> 1.8;
            default -> throw new IllegalArgumentException("Invalid Bus Type: " + travelClass);
        };
        return distanceKm * rate;
    }

    @Override
    public String getMode() {
        return "BUS";
    }
}
