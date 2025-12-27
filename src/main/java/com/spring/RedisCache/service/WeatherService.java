package com.spring.RedisCache.service;

import com.spring.RedisCache.entity.Weather;
import org.springframework.data.domain.Page;

import java.util.List;

public interface WeatherService {
    Weather createWeather(Weather weather);

    // READ ALL
    List<Weather> getAllWeather();

    // READ BY ID
    Weather getWeatherById(Long id);

    // UPDATE
    Weather updateWeather(Long id, Weather weather);

    // DELETE
    void deleteWeather(Long id);

    //READ PAGE WISE
    Page<Weather> getWeatherPage(int page, int size);

    List<Weather> getByCity(String city);
}