package com.driver.BookMyShow_Spring.Repositories;

import com.driver.BookMyShow_Spring.Models.Seat;
import org.springframework.data.jpa.repository.Lock;
import com.driver.BookMyShow_Spring.Models.BookingDetails;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingDetailsRepository extends JpaRepository<BookingDetails, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT bd FROM BookingDetails bd WHERE bd.show.showId = :showId and bd.seat.seatId IN :seatIds")
    List<BookingDetails> findBookedSeatsByShowAndSeats(
            @Param("showId") Integer showId, @Param("seatIds") List<Long> seatIds
    );

}
