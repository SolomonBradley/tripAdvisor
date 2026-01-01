package com.bradley.controller;

import com.bradley.dto.TravelRequest;
import com.bradley.dto.TravelResponse;
import com.bradley.service.TravelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/travel")
public class TravelController {

    private final TravelService travelService;

    public TravelController(TravelService travelService) {
        this.travelService = travelService;
    }

    @PostMapping("/estimate")
    public ResponseEntity<?> estimateTravel(@RequestBody TravelRequest request) {
        // Basic Validation
        if (request.source() == null || request.source().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "errorCode", "VALIDATION_ERROR",
                    "message", "source is required"));
        }
        // Although requirement says distanceKm is required, we calculate it.
        // But we should check if it's present if strict contract is needed.
        // For now, I'll be lenient or check if null.
        if (request.range() == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "errorCode", "VALIDATION_ERROR",
                    "message", "distanceKm is required"));
        }
        if (request.mode() == null) {
            return ResponseEntity.badRequest().body(Map.of(
                    "errorCode", "VALIDATION_ERROR",
                    "message", "mode is required"));
        }

        try {
            TravelResponse response = travelService.estimateTravelCost(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("Supported modes")) {
                return ResponseEntity.badRequest().body(Map.of(
                        "errorCode", "INVALID_MODE",
                        "message", e.getMessage()));
            }
            return ResponseEntity.badRequest().body(Map.of(
                    "errorCode", "VALIDATION_ERROR",
                    "message", e.getMessage()));
        }
    }
}
