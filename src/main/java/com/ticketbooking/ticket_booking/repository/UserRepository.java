package com.ticketbooking.ticket_booking.repository;

import com.ticketbooking.ticket_booking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}
