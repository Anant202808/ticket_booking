package com.ticketbooking.ticket_booking.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BookingResponse {
    private Long bookingId;
    private Long userId;
    private List<Long> seatIds;
    private Long showId;
    private LocalDateTime bookingTime;
    private BigDecimal totalAmount;
    private String status;

    public BookingResponse(Long bookingId, Long userId, List<Long> seatIds, Long showId, LocalDateTime bookingTime, BigDecimal totalAmount, String status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.seatIds = seatIds;
        this.showId = showId;
        this.bookingTime = bookingTime;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public Long getUserId() {
        return userId;
    }

    public List<Long> getSeatIds() {
        return seatIds;
    }

    public Long getShowId() {
        return showId;
    }

    public LocalDateTime getBookingTime() {
        return bookingTime;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }
}