package com.bradley.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class FlightCostStrategy implements TravelCostStrategy {

    private static final double BASE_FARE = 2500.0;
    private static final double PER_KM_RATE = 2.0;

    @Override
    public double calculateCost(double distanceKm, String travelClass) {
        // Flight cost formula doesn't explicitly use class in the requirement example,
        // but the interface requires it. We'll ignore it or maybe add a multiplier if
        // needed later.
        // Requirement says: cost = baseFare + (distanceKm * perKmRate)
        return BASE_FARE + (distanceKm * PER_KM_RATE);
    }

    @Override
    public String getMode() {
        return "FLIGHT";
    }
}
