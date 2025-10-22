package com.driver.BookMyShow_Spring.Dtos.RequestDtos;

public record TheatreDto(
    String name,
    String address,
    String city,
    Integer totalScreens
){}
