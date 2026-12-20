package com.ticketbooking.ticket_booking.repository;

import com.ticketbooking.ticket_booking.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingSeatRepository extends JpaRepository<BookingSeat, Long> {
}
