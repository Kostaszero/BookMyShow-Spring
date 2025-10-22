package com.driver.BookMyShow_Spring.Dtos.ResponseDtos;

import java.time.LocalDateTime;

public record ShowResDto(
        Integer showId,
        String screenName,
        LocalDateTime showTime
) {}
