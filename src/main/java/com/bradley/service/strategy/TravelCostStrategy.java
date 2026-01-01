package com.bradley.service.strategy;

public interface TravelCostStrategy {
    double calculateCost(double distanceKm, String travelClass);

    String getMode();
}
