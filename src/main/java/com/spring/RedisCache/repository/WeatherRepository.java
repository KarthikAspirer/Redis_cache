package com.spring.RedisCache.repository;

import com.spring.RedisCache.entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {
                List<Weather> findByCity(String city);
}
