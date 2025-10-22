package com.driver.BookMyShow_Spring.Controllers;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.BookingDto;
import com.driver.BookMyShow_Spring.Models.Booking;
import com.driver.BookMyShow_Spring.Services.BookingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/book")
    public Booking bookSeats(@RequestBody BookingDto bookingDto) {
        return bookingService.bookSeats(bookingDto);
    }
}
