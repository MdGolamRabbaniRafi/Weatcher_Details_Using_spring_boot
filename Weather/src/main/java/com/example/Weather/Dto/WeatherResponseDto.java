package com.example.Weather.Dto;

import lombok.Data;

@Data
public class WeatherResponseDto {

    private double latitude;
    private double longitude;
    private double temperatureCelsius;
    private double windKmh;
    private int humidity;
}
