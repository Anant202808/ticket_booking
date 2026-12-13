package com.ticketbooking.ticket_booking.repository;
import com.ticketbooking.ticket_booking.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie,Long>{

    
}
