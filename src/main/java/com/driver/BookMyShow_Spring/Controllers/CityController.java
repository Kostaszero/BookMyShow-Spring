package com.driver.BookMyShow_Spring.Controllers;

import com.driver.BookMyShow_Spring.Models.City;
import com.driver.BookMyShow_Spring.Services.CityService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/city")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @PostMapping("/add")
    public String addCity(@RequestBody City city){
        boolean addedCity = cityService.addCity(city);
        return (addedCity) ? "Added city: "+city.getName()+" successfully" : "City "+city.getName()+" already exists!";
    }

}
