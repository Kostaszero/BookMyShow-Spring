package com.driver.BookMyShow_Spring.Controllers;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.SeatDto;
import com.driver.BookMyShow_Spring.Services.SeatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/seat")
public class SeatController {
    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping("/add/all")
    public String addSeats(@RequestBody List<SeatDto> seatDtoList) {
        boolean result = seatService.addAllSeats(seatDtoList);
        return (result) ? "Seats are added successfully!" : "Error while adding Seats";
    }
}
