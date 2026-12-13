package com.ticketbooking.ticket_booking.dto;

public class MovieResponse {
    private Long id;
    private String title;
    private Integer durationMinutes;
    private String language;

    public MovieResponse(Long id, String title, Integer durationMinutes, String language) {
        this.id = id;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.language = language;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public String getLanguage() {
        return language;
    }
}
