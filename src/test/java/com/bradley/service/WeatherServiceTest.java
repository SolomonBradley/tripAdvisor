package com.bradley.service;

import com.bradley.client.WeatherClient;
import com.bradley.dto.WeatherApiResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherServiceTest {

    @Mock
    private WeatherClient weatherClient;

    @InjectMocks
    private WeatherService weatherService;

    @Test
    void getWeatherForCity_ShouldReturnWeatherInfo() {
        WeatherApiResponse.CurrentWeather current = new WeatherApiResponse.CurrentWeather(25.0, 0, "2023-01-01T12:00");
        WeatherApiResponse.Hourly hourly = new WeatherApiResponse.Hourly(List.of("2023-01-01T12:00"), List.of(0));
        WeatherApiResponse response = new WeatherApiResponse(current, hourly);

        when(weatherClient.getWeather(10.0, 20.0)).thenReturn(response);

        WeatherService.WeatherInfo info = weatherService.getWeatherForCity(10.0, 20.0);

        assertEquals("Clear sky", info.currentCondition());
        assertEquals("25.0°C", info.temperature());
    }
}
