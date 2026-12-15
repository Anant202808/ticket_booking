package com.ticketbooking.ticket_booking.dto;

import java.util.List;

public class HoldSeatsRequest {
    private List<Long> seatIds;
    private Long userId;

    public HoldSeatsRequest(List<Long> seatIds, Long userId) {
        this.seatIds = seatIds;
        this.userId = userId;
    }

    public List<Long> getSeatIds() {
        return seatIds;
    }

    public void setSeatIds(List<Long> seatIds) {
        this.seatIds = seatIds;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
