package com.spring.RedisCache.controller;

import com.spring.RedisCache.RedisCacheApplication;
import com.spring.RedisCache.entity.Weather;
import com.spring.RedisCache.service.CacheInspectionService;
import com.spring.RedisCache.service.WeatherService;
import com.spring.RedisCache.service.WeatherServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")

public class WeatherController {
    private final WeatherService weatherService;
    private final CacheInspectionService cacheInspectionService;
private static final Logger logger = LoggerFactory.getLogger(WeatherController.class);

    public WeatherController(WeatherService weatherService,CacheInspectionService cacheInspectionService) {
        this.weatherService = weatherService;
        this.cacheInspectionService =cacheInspectionService;
    }

    @GetMapping("/cacheData")
    public void getCacheData(){
        cacheInspectionService.printCacheContents("weather");
    }
    // CREATE
    @PostMapping
    //http://localhost:8080/weather
    public Weather createWeather(@RequestBody Weather weather) {
        return weatherService.createWeather(weather);
    }

    // READ ALL
    @GetMapping
    //http://localhost:8080/weather
    public List<Weather> getAllWeather() {
        return weatherService.getAllWeather();
    }

    // READ BY ID
    @GetMapping("/{id}")
    //http://localhost:8080/weather/1
    public Weather getWeatherById(@PathVariable Long id) {
        logger.info("Get call from Controller");
        Weather weather = weatherService.getWeatherById(id);
        return weather;
    }

    // UPDATE
    @PutMapping("/{id}")
    //http://localhost:8080/weather/1
    public Weather updateWeather(
            @PathVariable Long id,
            @RequestBody Weather weather) {
        return weatherService.updateWeather(id, weather);
    }

    // DELETE
    @DeleteMapping("/{id}")
    //http://localhost:8080/weather/1
    public String deleteWeather(@PathVariable Long id) {
        weatherService.deleteWeather(id);
        return "Weather deleted successfully";
    }
    @GetMapping("/pagination")
    //http://localhost:8080/weather/pagination?page=5&size=10
    public Page<Weather> getWeather(@RequestParam(defaultValue = "0") int page,
                                    @RequestParam(defaultValue = "10") int size) {
        return weatherService.getWeatherPage(page, size);
    }
    @GetMapping("/getByCity/{city}")
    //http://localhost:8080/weather/getByCity/Chennai
    public List<Weather> getByCity(@PathVariable String city){
        return weatherService.getByCity(city);
    }


}
