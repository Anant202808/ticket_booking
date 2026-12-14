package com.ticketbooking.ticket_booking.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ShowResponse {
    private Long id;
    private LocalDateTime showTime;
    private String screenName;
    private BigDecimal ticketPrice;
    private Long movieId;
    private String movieTitle;

    public ShowResponse(Long id, LocalDateTime showTime, String screenName, BigDecimal ticketPrice, Long movieId, String movieTitle) {
        this.id = id;
        this.showTime = showTime;
        this.screenName = screenName;
        this.ticketPrice = ticketPrice;
        this.movieId = movieId;
        this.movieTitle = movieTitle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public void setMovieTitle(String movieTitle) {
        this.movieTitle = movieTitle;
    }
}
