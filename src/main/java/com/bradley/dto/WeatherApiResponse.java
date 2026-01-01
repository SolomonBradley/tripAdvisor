package com.bradley.dto;

import java.util.List;

public record WeatherApiResponse(
        CurrentWeather current_weather,
        Hourly hourly) {
    public record CurrentWeather(
            double temperature,
            int weathercode,
            String time) {
    }

    public record Hourly(
            List<String> time,
            List<Integer> weathercode) {
    }
}
