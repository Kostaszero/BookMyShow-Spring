package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.MovieDto;
import com.driver.BookMyShow_Spring.Models.Movie;
import com.driver.BookMyShow_Spring.Repositories.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie addMovie(MovieDto movieDto) {
        Movie movie = movieDtoToMovie(movieDto);
        return movieRepository.save(movie);
//        if (movieRepository.findByTitle(movie.getTitle()) != null) return false;
//        movieRepository.save(movie);
//        return true;
    }

    private Movie movieDtoToMovie(MovieDto movieDto) {
        Movie movie = new Movie();
        movie.setTitle(movieDto.title());
        movie.setDurationMin(movieDto.duration());
        movie.setRating(movieDto.rating());
        movie.setReleaseDate(movieDto.releaseDate());
        return movie;
    }

    public Movie getMovie(Integer movieId) {
        return movieRepository.findById(movieId).orElseThrow(() -> new IllegalArgumentException("Movie ID: "+movieId+" not found"));
    }


}
