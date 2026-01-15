package com.example.Weather.Service;

import com.example.Weather.Dto.WeatherResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponseDto getWeatherByCity(String city) {

        String url = apiUrl + "?key=" + apiKey + "&q=" + city;

        Map<String, Object> response = restTemplate.getForObject(url, Map.class);

        Map location = (Map) response.get("location");
        Map current = (Map) response.get("current");

        WeatherResponseDto dto = new WeatherResponseDto();
        dto.setLatitude((Double) location.get("lat"));
        dto.setLongitude((Double) location.get("lon"));
        dto.setTemperatureCelsius((Double) current.get("temp_c"));
        dto.setWindKmh((Double) current.get("wind_kph"));
        dto.setHumidity((Integer) current.get("humidity"));

        return dto;
    }
}

