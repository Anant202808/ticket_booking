package com.ticketbooking.ticket_booking.repository;

import com.ticketbooking.ticket_booking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}