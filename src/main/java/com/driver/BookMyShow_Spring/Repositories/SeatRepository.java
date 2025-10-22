package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.BookingDetails;
import com.driver.BookMyShow_Spring.Models.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository  extends JpaRepository<Seat, Long> {
}
