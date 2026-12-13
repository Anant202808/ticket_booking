package com.ticketbooking.ticket_booking.dto;
import jakarta.validation.constraints.*;

public class UpdateMovieRequest {
    @NotBlank(message = "Movie title can't be blank")
    private String title;
    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be positive")
    private Integer durationMinutes;
    @NotBlank(message = "Language can't be blank")
    private String language;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
