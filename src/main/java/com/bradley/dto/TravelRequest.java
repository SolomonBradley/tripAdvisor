package com.bradley.dto;

public record TravelRequest(
                String source,
                Double range,
                String mode,
                String travelClass) {
}
