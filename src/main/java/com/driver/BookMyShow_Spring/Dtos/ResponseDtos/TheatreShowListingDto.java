package com.driver.BookMyShow_Spring.Dtos.ResponseDtos;

import java.time.LocalDateTime;

public record TheatreShowListingDto(
        String theatreName,
        String theatreAddress,
        Integer showId,
        String screenName,
        LocalDateTime showTime
) {}
