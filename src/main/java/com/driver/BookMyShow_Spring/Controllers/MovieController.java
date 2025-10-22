package com.driver.BookMyShow_Spring.Controllers;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.MovieDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.MovieResDto;
import com.driver.BookMyShow_Spring.Models.Movie;
import com.driver.BookMyShow_Spring.Services.MovieService;
import com.driver.BookMyShow_Spring.Services.ShowService;
import com.driver.BookMyShow_Spring.Services.TheatreService;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {
    private final MovieService movieService;
    private final TheatreService theatreService;
    private final ShowService showService;

    public MovieController(MovieService movieService, TheatreService theatreService, ShowService showService) {
        this.movieService = movieService;
        this.theatreService = theatreService;
        this.showService = showService;
    }

    @PostMapping("/add")
    public Movie addMovie(@RequestBody MovieDto movieDto) {
        return movieService.addMovie(movieDto); // Change return type to DTO

//        boolean addedMovie = movieService.addMovie(movieDto);
//        return (addedMovie) ? "Movie has been added successfully" : "Movie already exists!";
    }

    @GetMapping("/all/{city}")
    public List<MovieResDto> getAllMoviesInCityByShows(@PathVariable String city) {
        return showService.getAllMoviesInCityByShows(city);
    }

    // update movie attribute

}
