package com.example.weather.service;

import com.example.weather.model.Weather;
import org.springframework.stereotype.Service;

@Service
public class WeatherServiceImpl implements WeatherService {
    @Override
    public Weather fetchWeatherData(String location) {
        // stub – replace later with real API call
        return new Weather(30.0, 40.0, "Sunny"); // temp, humidity, desc
    }
}
