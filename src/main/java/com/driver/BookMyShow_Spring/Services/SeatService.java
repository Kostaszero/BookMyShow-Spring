package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.SeatDto;
import com.driver.BookMyShow_Spring.Models.Screen;
import com.driver.BookMyShow_Spring.Models.Seat;
import com.driver.BookMyShow_Spring.Repositories.ScreenRepository;
import com.driver.BookMyShow_Spring.Repositories.SeatRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeatService {
    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(SeatRepository seatRepository, ScreenRepository screenRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }

    public boolean addAllSeats(List<SeatDto> seatDtoList){
        List<Seat> newSeats = seatDtoList.stream().map(this::seatDtoToSeat).toList();
        return !seatRepository.saveAll(newSeats).isEmpty();
    }

    private Seat seatDtoToSeat(SeatDto seatDto) {
        Seat seat = new Seat();
        Screen screen = screenRepository.findById(seatDto.screenId()).orElseThrow(() ->
                new EntityNotFoundException("Screen not found with ID: "+seatDto.screenId()));
        seat.setScreen(screen);
        seat.setSeatNo(seatDto.seatNo());
        seat.setSeatType(seatDto.seatType());
        return seat;
    }
}
