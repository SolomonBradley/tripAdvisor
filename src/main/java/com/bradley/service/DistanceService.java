package com.bradley.service;

import org.springframework.stereotype.Service;

import com.bradley.dto.SourceLocation;

@Service
public class DistanceService {

    private static final int EARTH_RADIUS_KM = 6371;

    public double calculateDistance(SourceLocation c1, SourceLocation c2) {
        double lat1 = c1.latitude();
        double lon1 = c1.longitude();
        double lat2 = c2.latitude();
        double lon2 = c2.longitude();

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }
}
