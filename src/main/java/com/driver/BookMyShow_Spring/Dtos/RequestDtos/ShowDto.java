package com.driver.BookMyShow_Spring.Dtos.RequestDtos;

import java.time.LocalDateTime;

public record ShowDto(
    Integer movieId,
    LocalDateTime showTime,
    String screenName,
    Integer theatreId
){}
