package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScreenRepository extends JpaRepository<Screen, Integer> {
    public Screen findByNameAndTheatre_TheatreID(String name, Integer theatreId);
}
