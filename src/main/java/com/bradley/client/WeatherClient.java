package com.bradley.client;

import com.bradley.dto.WeatherApiResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(url = "https://api.open-meteo.com/v1")
public interface WeatherClient {

    @GetExchange("/forecast?current_weather=true&hourly=weathercode&timezone=auto")
    WeatherApiResponse getWeather(@RequestParam("latitude") double latitude,
            @RequestParam("longitude") double longitude);
}
