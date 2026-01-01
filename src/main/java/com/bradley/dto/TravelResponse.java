package com.bradley.dto;

import java.util.List;
import com.bradley.service.WeatherService;

public record TravelResponse(List<Spot> Spots) {
    public record Spot(
            Route route,
            String mode,
            String travelClass,
            double estimatedCost,
            String currency,
            double estimatedDurationHours,
            String ApxCost,
            WeatherService.WeatherInfo weather) {
    }

    public record Route(
            String destination,
            double distanceKm) {
    }
}
