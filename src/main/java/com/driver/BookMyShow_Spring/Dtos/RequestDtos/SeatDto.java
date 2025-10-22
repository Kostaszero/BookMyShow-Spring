package com.driver.BookMyShow_Spring.Dtos.RequestDtos;

import com.driver.BookMyShow_Spring.Enums.SeatType;

public record SeatDto(
   Integer screenId,
   SeatType seatType,
   String seatNo
) {}
