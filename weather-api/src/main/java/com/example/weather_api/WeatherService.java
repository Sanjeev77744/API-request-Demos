package com.example.weather_api;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Service
public class WeatherService {
     private static final Map<String, Weather> weatherData = new HashMap<>();
     @PostConstruct
        public void initData() {
            weatherData.put("london", new Weather("London", 15.0, "Celsius", "Cloudy with a chance of rain"));
            weatherData.put("new york", new Weather("New York", 22.5, "Celsius", "Sunny and clear"));
            weatherData.put("tokyo", new Weather("Tokyo", 19.0, "Celsius", "Light rain showers"));
            weatherData.put("sydney", new Weather("Sydney", 25.0, "Celsius", "Hot and humid"));
        }
        public Weather getWeatherForCity(String city) {
            if (city == null) {
                return null;
            }
            return weatherData.get(city.toLowerCase());
        }
    }

