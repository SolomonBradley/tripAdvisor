package com.bradley.service.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrainCostStrategyTest {

    private final TrainCostStrategy strategy = new TrainCostStrategy();

    @Test
    void calculateCost_ShouldReturnCorrectCostFor3A() {
        double cost = strategy.calculateCost(100, "3A");
        assertEquals(160.0, cost, 0.01);
    }

    @Test
    void calculateCost_ShouldThrowExceptionForInvalidClass() {
        assertThrows(IllegalArgumentException.class, () -> strategy.calculateCost(100, "INVALID"));
    }
}
