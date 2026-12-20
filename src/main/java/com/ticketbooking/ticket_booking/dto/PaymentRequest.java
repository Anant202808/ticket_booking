package com.ticketbooking.ticket_booking.dto;

public class PaymentRequest {
    private Boolean success;

    public PaymentRequest(Boolean success) {
        this.success = success;
    }

    public PaymentRequest() {
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }
}
