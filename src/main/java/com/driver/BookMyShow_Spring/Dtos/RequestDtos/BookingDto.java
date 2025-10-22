package com.driver.BookMyShow_Spring.Dtos.RequestDtos;

import java.util.List;

public record BookingDto(
   Integer showId,
   List<Long> seatIds,
   Long userId
) {}
