package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.Theatre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheatreRepository extends JpaRepository<Theatre, Integer> {
    List<Theatre> findByCity_name(String cityName);
}
