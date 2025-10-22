package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.MovieResDto;
import com.driver.BookMyShow_Spring.Dtos.ResponseDtos.TheatreShowListingDto;
import com.driver.BookMyShow_Spring.Models.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Integer> {

    @Query(
            "SELECT DISTINCT new com.driver.BookMyShow_Spring.Dtos.ResponseDtos.MovieResDto(m.movieId, m.title, m.durationMin) " +
                    "FROM Show s " +
                    "JOIN s.movie m " +
                    "JOIN s.screen sc " +
                    "JOIN sc.theatre t " +
                    "JOIN t.city c " +
                    "WHERE c.name = :cityName"
    )
    List<MovieResDto> findDistinctMoviesByCityName(@Param("cityName") String cityName);

    @Query(
            "SELECT new com.driver.BookMyShow_Spring.Dtos.ResponseDtos.TheatreShowListingDto(" +
                    "t.name, t.address, s.id, sc.name, s.showTime ) " +
                    "FROM Show s " +
                    "JOIN s.movie m " +
                    "JOIN s.screen sc " +
                    "JOIN sc.theatre t " +
                    "JOIN t.city c " +
                    "WHERE c.name = :cityName " +
                    "AND m.title = :movieTitle " +
                    "ORDER BY t.name, s.showTime"
    )
    List<TheatreShowListingDto> findShowsByCityAndMovie(@Param("cityName") String cityName, @Param("movieTitle") String movieTitle);
}
