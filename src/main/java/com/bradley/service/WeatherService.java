package com.bradley.service;

import com.bradley.client.WeatherClient;
import com.bradley.dto.WeatherApiResponse;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    private final WeatherClient weatherClient;

    public WeatherService(WeatherClient weatherClient) {
        this.weatherClient = weatherClient;
    }

    public WeatherInfo getWeatherForCity(double lat, double lon) {
        try {
            WeatherApiResponse response = weatherClient.getWeather(lat, lon);

            if (response == null || response.current_weather() == null) {
                return new WeatherInfo("Unknown", "N/A");
            }

            int currentCode = response.current_weather().weathercode();
            double temp = response.current_weather().temperature();
            String currentCondition = decodeWeatherCode(currentCode);

            return new WeatherInfo(currentCondition, temp + "°C");

        } catch (Exception e) {
            // Fallback if API fails
            return new WeatherInfo("Unavailable", "N/A");
        }
    }

    private String decodeWeatherCode(int code) {
        return switch (code) {
            case 0 -> "Clear sky";
            case 1, 2, 3 -> "Mainly clear, partly cloudy, and overcast";
            case 45, 48 -> "Fog and depositing rime fog";
            case 51, 53, 55 -> "Drizzle: Light, moderate, and dense intensity";
            case 56, 57 -> "Freezing Drizzle: Light and dense intensity";
            case 61, 63, 65 -> "Rain: Slight, moderate and heavy intensity";
            case 66, 67 -> "Freezing Rain: Light and heavy intensity";
            case 71, 73, 75 -> "Snow fall: Slight, moderate, and heavy intensity";
            case 77 -> "Snow grains";
            case 80, 81, 82 -> "Rain showers: Slight, moderate, and violent";
            case 85, 86 -> "Snow showers slight and heavy";
            case 95 -> "Thunderstorm: Slight or moderate";
            case 96, 99 -> "Thunderstorm with slight and heavy hail";
            default -> "Unknown code: " + code;
        };
    }

    public record WeatherInfo(
            String currentCondition,
            String temperature) {
    }
}
