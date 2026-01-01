package com.bradley.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class TrainCostStrategy implements TravelCostStrategy {

    @Override
    public double calculateCost(double distanceKm, String travelClass) {
        double rate = switch (travelClass.toUpperCase()) {
            case "SLEEPER" -> 0.7;
            case "3A" -> 1.6;
            case "2A" -> 2.5;
            case "1A" -> 4.5;
            default -> throw new IllegalArgumentException("Invalid Train Class: " + travelClass);
        };
        return distanceKm * rate;
    }

    @Override
    public String getMode() {
        return "TRAIN";
    }
}
