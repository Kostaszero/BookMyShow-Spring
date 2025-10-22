package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CityRepository extends JpaRepository<City, Integer> {
    public Optional<City> findByName(String cityName);
}
