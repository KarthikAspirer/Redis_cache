package com.spring.RedisCache.service;

import com.spring.RedisCache.controller.WeatherController;
import com.spring.RedisCache.entity.Weather;
import com.spring.RedisCache.repository.WeatherRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeatherServiceImpl implements WeatherService{
    private final WeatherRepository weatherRepository;
    private static final Logger logger = LoggerFactory.getLogger(WeatherServiceImpl.class);

    public WeatherServiceImpl(WeatherRepository weatherRepository) {
        this.weatherRepository = weatherRepository;
    }
    @Override
    @CachePut(value = "weather", key = "#result.id")
    public Weather createWeather(Weather weather) {
        return weatherRepository.save(weather);
    }

    @Override
    @Cacheable(value = "weatherPage")
    public List<Weather> getAllWeather() {
        return weatherRepository.findAll();
    }

    @Override
    @Cacheable(value = "weather",key = "#id")
    public Weather getWeatherById(Long id) {
        logger.info("Get data from DB");
        return weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found"));
    }

    @Override
    @CachePut(value = "weather",key = "#id")
    public Weather updateWeather(Long id, Weather weather) {
        Weather weatherInDb =  weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found"));
        weatherInDb.setCity(weather.getCity());
        weatherInDb.setCondition(weather.getCondition());
        weatherInDb.setTemperature(weather.getTemperature());
        weatherInDb.setHumidity(weather.getHumidity());

        return weatherRepository.save(weatherInDb);
    }

    @Override
    @CacheEvict(value = "weather",key = "#id")
    public void deleteWeather(Long id) {
        weatherRepository.deleteById(id);
    }

    @Override
    @Cacheable(value = "weatherPage", key = "#page + '-' + #size")
    public Page<Weather> getWeatherPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return weatherRepository.findAll(pageable);
    }

    @Override
    @CachePut(value = "weatherCity", key = "#city")
    public List<Weather> getByCity(String city) {
        return  weatherRepository.findByCity(city);
    }
}
