package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Movie findByTitle(String title);
}
