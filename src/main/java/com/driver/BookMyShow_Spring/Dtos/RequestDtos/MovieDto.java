package com.driver.BookMyShow_Spring.Dtos.RequestDtos;


import java.sql.Date;

public record MovieDto(
    String title,
    Integer duration,
    Double rating,
    Date releaseDate
) {}
