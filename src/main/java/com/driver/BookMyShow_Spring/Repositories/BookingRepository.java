package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
