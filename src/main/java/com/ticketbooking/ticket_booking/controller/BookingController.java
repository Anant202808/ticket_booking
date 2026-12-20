package com.ticketbooking.ticket_booking.controller;

import com.ticketbooking.ticket_booking.dto.BookingResponse;
import com.ticketbooking.ticket_booking.dto.CreateBookingRequest;
import com.ticketbooking.ticket_booking.dto.PaymentRequest;
import com.ticketbooking.ticket_booking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse createBooking(@Valid @RequestBody CreateBookingRequest createBookingRequest){
        return bookingService.bookSeats(createBookingRequest);
    }
    @GetMapping("/user/{userId}")
    public List<BookingResponse> bookingHistory(@PathVariable Long userId){
        return bookingService.getBookingHistory(userId);
    }
    @GetMapping("/{bookingId}")
    public BookingResponse getBookingById(@PathVariable Long bookingId){
        return bookingService.getBookingResponseById(bookingId);
    }
    @PostMapping("/{bookingId}/payment")
    @ResponseStatus(HttpStatus.OK)
    public void processPayment(@PathVariable Long bookingId, @RequestBody PaymentRequest paymentRequest) {
        bookingService.processPayment(bookingId, paymentRequest);
    }
}

