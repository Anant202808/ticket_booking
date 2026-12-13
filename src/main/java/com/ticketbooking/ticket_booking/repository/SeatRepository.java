package com.ticketbooking.ticket_booking.repository;

import com.ticketbooking.ticket_booking.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SeatRepository extends JpaRepository<Seat, Long> {

}