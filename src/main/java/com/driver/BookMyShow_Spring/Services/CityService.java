package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Models.City;
import com.driver.BookMyShow_Spring.Repositories.CityRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CityService {
    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public boolean addCity(City city) {
        Optional<City> cityOptional = cityRepository.findByName(city.getName());
        if (cityOptional.isPresent()) return false;
        cityRepository.save(city);
        return true;
    }

}
