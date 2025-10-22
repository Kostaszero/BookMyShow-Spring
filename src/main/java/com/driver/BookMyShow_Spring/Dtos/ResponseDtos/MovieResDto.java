package com.driver.BookMyShow_Spring.Dtos.ResponseDtos;

import java.sql.Date;

public record MovieResDto (
        Integer movieId,
        String title,
        Integer durationMin
//        Double rating,
//        Date releaseDate
) {}
