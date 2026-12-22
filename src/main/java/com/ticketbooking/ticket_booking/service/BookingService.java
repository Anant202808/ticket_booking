
package com.ticketbooking.ticket_booking.service;

import com.ticketbooking.ticket_booking.dto.BookingResponse;
import com.ticketbooking.ticket_booking.dto.CreateBookingRequest;
import com.ticketbooking.ticket_booking.dto.PaymentRequest;
import com.ticketbooking.ticket_booking.entity.*;
import com.ticketbooking.ticket_booking.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking.repository.BookingRepository;
import com.ticketbooking.ticket_booking.repository.BookingSeatRepository;
import com.ticketbooking.ticket_booking.repository.ShowSeatRepository;
import com.ticketbooking.ticket_booking.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ShowSeatRepository showSeatRepository;
    private final BookingSeatRepository bookingSeatRepository;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          ShowSeatRepository showSeatRepository,
                          BookingSeatRepository bookingSeatRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.showSeatRepository = showSeatRepository;
        this.bookingSeatRepository = bookingSeatRepository;
    }

    @Transactional
    public BookingResponse bookSeats(CreateBookingRequest bookingRequest) {

        User user = userRepository.findById(bookingRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<Long> seatIds = bookingRequest.getSeatIds();
        if (seatIds == null || seatIds.isEmpty()) {
            throw new IllegalArgumentException("At least one seat must be selected");
        }
        Set<Long> uniqueSeatIds = new HashSet<>(seatIds);
        if(seatIds.size()!=uniqueSeatIds.size()){
            throw  new IllegalArgumentException("Duplicate seat IDs are not allowed");
        }

        List<ShowSeat> showSeats = showSeatRepository.findByShowIdAndSeatIdIn(
                bookingRequest.getShowId(), seatIds);

        if (showSeats.size() != seatIds.size()) {
            throw new ResourceNotFoundException("Some seats are invalid for this show");
        }

        for (ShowSeat showSeat : showSeats) {
            if (!"HELD".equals(showSeat.getStatus())
                    || !bookingRequest.getUserId().equals(showSeat.getHeldBy())
                    || showSeat.getHeldUntil() == null
                    || showSeat.getHeldUntil().isBefore(LocalDateTime.now())) {
                throw new IllegalStateException("One or more seats are not valid for booking");
            }
        }

        BigDecimal totalAmount = showSeats.get(0).getShow()
                .getTicketPrice().multiply(BigDecimal.valueOf(showSeats.size()));
        LocalDateTime bookingTime = LocalDateTime.now();
        LocalDateTime paymentDeadline = bookingTime.plusMinutes(5);

        Booking booking = new Booking(
                user,
                new ArrayList<>(),
                bookingTime,
                paymentDeadline,
                totalAmount,
                "PENDING"
        );

        booking = bookingRepository.save(booking);

        List<Long> bookingSeatIds = new ArrayList<>();

        for (ShowSeat showSeat : showSeats) {
            BookingSeat bookingSeat = new BookingSeat(booking, showSeat);

            bookingSeatRepository.save(bookingSeat);
            booking.getBookingSeats().add(bookingSeat);

            showSeat.setStatus("PENDING");
            showSeat.setHeldBy(null);
            showSeat.setHeldUntil(null);

            bookingSeatIds.add(showSeat.getSeat().getId());
        }

        return new BookingResponse(
                booking.getId(),
                user.getId(),
                bookingSeatIds,
                bookingRequest.getShowId(),
                booking.getBookingTime(),
                totalAmount,
                booking.getStatus()
        );
    }

    @Transactional(readOnly = true)
    public List<BookingResponse> getBookingHistory(Long userId) {

        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User doesn't exist"));

        List<Booking> bookings = bookingRepository.findByUser_Id(userId);
        List<BookingResponse> bookingResponses = new ArrayList<>();

        for (Booking booking : bookings) {

            List<BookingSeat> bookingSeats = booking.getBookingSeats();
            List<Long> bookingSeatIds = new ArrayList<>();

            Show show = bookingSeats.get(0).getShowSeat().getShow();
            Long showId = show.getId();

            for (BookingSeat bookingSeat : bookingSeats) {
                ShowSeat showSeat = bookingSeat.getShowSeat();
                Seat seat = showSeat.getSeat();
                bookingSeatIds.add(seat.getId());
            }

            BookingResponse bookingResponse = new BookingResponse(
                    booking.getId(),
                    userId,
                    bookingSeatIds,
                    showId,
                    booking.getBookingTime(),
                    booking.getTotalAmount(),
                    booking.getStatus()
            );

            bookingResponses.add(bookingResponse);
        }

        return bookingResponses;
    }

    @Transactional(readOnly = true)
    public BookingResponse getBookingResponseById(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking doesn't exist"));

        User user = booking.getUser();
        List<BookingSeat> bookingSeats = booking.getBookingSeats();
        List<Long> seatIds = new ArrayList<>();

        Show show = bookingSeats.get(0).getShowSeat().getShow();

        for (BookingSeat bookingSeat : bookingSeats) {
            ShowSeat showSeat = bookingSeat.getShowSeat();
            Seat seat = showSeat.getSeat();
            seatIds.add(seat.getId());
        }

        return new BookingResponse(
                bookingId,
                user.getId(),
                seatIds,
                show.getId(),
                booking.getBookingTime(),
                booking.getTotalAmount(),
                booking.getStatus()
        );
    }

    @Transactional
    public void processPayment(Long bookingId, PaymentRequest paymentRequest) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking doesn't exist"));

        if (!"PENDING".equals(booking.getStatus())) {
            throw new IllegalStateException(
                    "Payment can only be processed for pending bookings");
        }
        if(!booking.getPaymentDeadline().isAfter(LocalDateTime.now())){
            booking.setStatus("FAILED");
            for(BookingSeat bookingSeat: booking.getBookingSeats()){
                ShowSeat showSeat = bookingSeat.getShowSeat();
                showSeat.setStatus("AVAILABLE");
                showSeat.setHeldBy(null);
                showSeat.setHeldUntil(null);

            }
            return;
        }

        if (paymentRequest.getSuccess() == null) {
            throw new IllegalArgumentException("Payment result is required");
        }

        if (paymentRequest.getSuccess()) {

            booking.setStatus("CONFIRMED");

            List<BookingSeat> bookingSeats = booking.getBookingSeats();

            for (BookingSeat bookingSeat : bookingSeats) {
                ShowSeat showSeat = bookingSeat.getShowSeat();
                showSeat.setStatus("BOOKED");
            }
            return;
        } else {

            booking.setStatus("FAILED");

            List<BookingSeat> bookingSeats = booking.getBookingSeats();

            for (BookingSeat bookingSeat : bookingSeats) {
                ShowSeat showSeat = bookingSeat.getShowSeat();
                showSeat.setStatus("AVAILABLE");
                showSeat.setHeldBy(null);
                showSeat.setHeldUntil(null);
            }
        }
    }
}
