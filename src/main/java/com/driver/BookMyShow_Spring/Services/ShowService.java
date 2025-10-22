package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.ShowDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.MovieResDto;
import com.driver.BookMyShow_Spring.Models.Movie;
import com.driver.BookMyShow_Spring.Models.Screen;
import com.driver.BookMyShow_Spring.Models.Show;
import com.driver.BookMyShow_Spring.Repositories.ShowRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowService {
    private final ShowRepository showRepository;
    private final MovieService movieService;
    private final ScreenService screenService;

    public ShowService(ShowRepository showRepository, MovieService movieService, ScreenService screenService) {
        this.showRepository = showRepository;
        this.movieService = movieService;
        this.screenService = screenService;
    }

    public boolean addShow(ShowDto showDto) {
        Show show = showDtoToShow(showDto);
        showRepository.save(show);
        return true;
    }

    private Show showDtoToShow(ShowDto showDto) {
        Show show = new Show();
        Movie movie = movieService.getMovie(showDto.movieId());
        show.setMovie(movie);
        Screen screen = screenService.getScreen(showDto.screenName(), showDto.theatreId());
        show.setScreen(screen);
        show.setShowTime(showDto.showTime());
        return show;
    }


    public List<MovieResDto> getAllMoviesInCityByShows(String cityName) {
        return showRepository.findDistinctMoviesByCityName(cityName);
    }
}
