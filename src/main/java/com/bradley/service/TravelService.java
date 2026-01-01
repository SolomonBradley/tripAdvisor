package com.bradley.service;

import com.bradley.dao.LatLongDao;
import com.bradley.dao.CostDao;
import com.bradley.dto.SourceLocation;
import com.bradley.dto.TravelRequest;
import com.bradley.dto.TravelResponse;
import com.bradley.service.strategy.TravelCostStrategy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class TravelService {

    private final LatLongDao latLongDao;
    private final CostDao costDao;
    private final DistanceService distanceService;
    private final Map<String, TravelCostStrategy> strategyMap;
    private final WeatherService weatherService;

    public TravelService(LatLongDao latLongDao,
            CostDao costDao,
            DistanceService distanceService,
            List<TravelCostStrategy> strategies,
            WeatherService weatherService) {
        this.latLongDao = latLongDao;
        this.costDao = costDao;
        this.distanceService = distanceService;
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(s -> s.getMode().toUpperCase(), Function.identity()));
        this.weatherService = weatherService;
    }

    public TravelResponse estimateTravelCost(TravelRequest request) {
        String mode = request.mode().toUpperCase();
        if (!strategyMap.containsKey(mode)) {
            throw new IllegalArgumentException("Supported modes are TRAIN, FLIGHT, BUS");
        }

        SourceLocation sourceCity = new SourceLocation("", Double.parseDouble(request.source().split(",")[0]),
                Double.parseDouble(request.source().split(",")[1]));

        TravelCostStrategy strategy = strategyMap.get(mode);
        List<TravelResponse.Spot> spots = new ArrayList<>();

        List<SourceLocation> nearestCities = latLongDao.findAll().stream()
                .sorted(java.util.Comparator
                        .comparingDouble(city -> distanceService.calculateDistance(sourceCity, city)))
                .limit(5)
                .collect(Collectors.toList());

        for (SourceLocation destinationCity : nearestCities) {

            double distance = distanceService.calculateDistance(sourceCity, destinationCity);
            double estimatedCost = strategy.calculateCost(distance, request.travelClass());
            String apxCost = costDao.getApproxCost(destinationCity.name());

            // Fetch Weather
            WeatherService.WeatherInfo weather = weatherService.getWeatherForCity(destinationCity.latitude(),
                    destinationCity.longitude());

            // Estimated duration (rough logic for demo)
            // Train: ~80 km/h, Flight: ~600 km/h, Bus: ~60 km/h
            double speed = switch (mode) {
                case "FLIGHT" -> 600.0;
                case "TRAIN" -> 80.0;
                default -> 60.0;
            };
            double duration = distance / speed;

            TravelResponse.Route route = new TravelResponse.Route(destinationCity.name(), Math.round(distance));

            spots.add(new TravelResponse.Spot(
                    route,
                    mode,
                    request.travelClass(),
                    Math.round(estimatedCost),
                    "INR",
                    Math.round(duration * 10.0) / 10.0, // 1 decimal place
                    apxCost,
                    weather));
        }

        return new TravelResponse(spots);
    }
}
