package com.driver.BookMyShow_Spring.Services;

import com.driver.BookMyShow_Spring.Dtos.RequestDtos.BookingDto;
import com.driver.BookMyShow_Spring.Enums.BookingStatus;
import com.driver.BookMyShow_Spring.Models.*;
import com.driver.BookMyShow_Spring.Repositories.*;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingDetailsRepository bookingDetailsRepository;
    private final ShowRepository showRepository;
    private final UserRepository userRepository;
    private final SeatRepository seatRepository;

    public BookingService(BookingRepository bookingRepository, BookingDetailsRepository bookingDetailsRepository, ShowRepository showRepository, UserRepository userRepository, SeatRepository seatRepository) {
        this.bookingRepository = bookingRepository;
        this.bookingDetailsRepository = bookingDetailsRepository;
        this.showRepository = showRepository;
        this.userRepository = userRepository;
        this.seatRepository = seatRepository;
    }

    @Transactional
    public Booking bookSeats(BookingDto bookingDto) {
        Show show = showRepository.findById(bookingDto.showId()).orElseThrow(() -> new EntityNotFoundException("Show not found with ID: "+bookingDto.showId()));
        User user = userRepository.findById(bookingDto.userId()).orElseThrow(() -> new EntityNotFoundException("User not found with ID: "+bookingDto.userId()));

        List<BookingDetails> alreadyBooked = bookingDetailsRepository
                .findBookedSeatsByShowAndSeats(bookingDto.showId(), bookingDto.seatIds());

        // Locking
        if (!alreadyBooked.isEmpty())
            throw new RuntimeException("One or more selected seats are unavailable!");

        List<Seat> seatsToBook = seatRepository.findAllById(bookingDto.seatIds());

        if (seatsToBook.size() != bookingDto.seatIds().size())
            throw new EntityNotFoundException("One or more seat IDs are invalid or do not exist.");

        BigDecimal ticketPrice =  BigDecimal.valueOf(100.0); // show.getTicketPrice();
        BigDecimal totalAmount = ticketPrice.multiply(BigDecimal.valueOf(seatsToBook.size()));
        // Need to calculate ticketPrice by seatType

        // Record the overall booking
        Booking newBooking = new Booking();
        newBooking.setUser(user);
        newBooking.setBookingTime(LocalDateTime.now());
        newBooking.setStatus(BookingStatus.CONFIRMED);
        newBooking.setTotalAmount(totalAmount);

        bookingRepository.save(newBooking);

        // Record each booked seat in booked_details
        List<BookingDetails> bookingDetailsList = seatsToBook.stream().map(seat -> {
            BookingDetails details = new BookingDetails();
            details.setBooking(newBooking);
            details.setBookedAt(newBooking.getBookingTime());
            details.setShow(show);
            details.setSeat(seat);
            details.setPricePaid(BigDecimal.valueOf(100.0));
            return details;
        }).toList();

        bookingDetailsRepository.saveAll(bookingDetailsList);

        // Releasing Locks
        return newBooking;
    }
}
