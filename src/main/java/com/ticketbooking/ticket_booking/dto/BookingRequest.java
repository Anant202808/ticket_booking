package com.ticketbooking.ticket_booking.dto;

import java.util.List;

public class BookingRequest {
    private Long userId;
    private List<Long> seatIds;

    public BookingRequest(Long userId, List<Long> seatIds) {
        this.userId = userId;
        this.seatIds = seatIds;
    }
    public BookingRequest(){}

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<Long> getSeatIds() {
        return seatIds;
    }

    public void setSeatIds(List<Long> seatIds) {
        this.seatIds = seatIds;
    }
}
