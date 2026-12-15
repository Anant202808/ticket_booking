package com.ticketbooking.ticket_booking.service;

import com.ticketbooking.ticket_booking.repository.BookingRepository;
import com.ticketbooking.ticket_booking.repository.ShowSeatRepository;
import com.ticketbooking.ticket_booking.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowSeatRepository showSeatRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository, ShowSeatRepository showSeatRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.showSeatRepository = showSeatRepository;
    }
    public B
}
