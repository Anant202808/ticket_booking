package com.ticketbooking.ticket_booking.repository;

import com.ticketbooking.ticket_booking.entity.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat,Long> {
    List<ShowSeat> findByShowId(Long showId);
    List<ShowSeat> findByShowIdAndSeatIdIn(Long showId,List<Long> seatIds);
    List<ShowSeat> findByStatusAndHeldUntilLessThanEqual(
            String status,
            LocalDateTime now
    );
}
