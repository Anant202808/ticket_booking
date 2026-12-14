package com.ticketbooking.ticket_booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreateShowRequest {
    @NotNull(message = "Movie id can't be blank")
    private Long movieId;
    @NotNull(message = "Date and Time can't be blank")
    private LocalDateTime showTime;
    @NotBlank(message = "Screen name can't be blank")
    private String screenName;
    @NotNull(message = "Ticket price can't be null")
    @Positive(message = "Ticket price must be positive")
    private BigDecimal ticketPrice;

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public LocalDateTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDateTime showTime) {
        this.showTime = showTime;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public BigDecimal getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(BigDecimal ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
