package com.ticketbooking.ticket_booking.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "movies")

public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(name = "duration_minutes")
    private Integer durationMinutes;
    private String language;

    public Movie(){
    }
    public Movie(String title,Integer durationMinutes,String language){
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.language = language;
    }

    public Long getId() {
        return id;
    }
    public String getTitle(){
        return title;
    }
    public Integer getDurationMinutes(){
        return durationMinutes;
    }
    public String getLanguage() {
        return language;
    }
    public  void setTitle(String title){
        this.title = title;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
