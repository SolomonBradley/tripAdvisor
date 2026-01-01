package com.bradley.service;

import org.junit.jupiter.api.Test;

import com.bradley.dto.SourceLocation;

import static org.junit.jupiter.api.Assertions.*;

class DistanceServiceTest {

    private final DistanceService distanceService = new DistanceService();

    @Test
    void calculateDistance_ShouldReturnCorrectDistance() {
        SourceLocation hyderabad = new SourceLocation("Hyderabad", 17.3850, 78.4867);
        SourceLocation bangalore = new SourceLocation("Bangalore", 12.9716, 77.5946);

        double distance = distanceService.calculateDistance(hyderabad, bangalore);

        // Expected distance is approx 500km
        assertTrue(distance > 490 && distance < 510, "Distance should be around 500km");
    }
}
