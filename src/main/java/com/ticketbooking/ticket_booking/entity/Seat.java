package com.ticketbooking.ticket_booking.entity;
import jakarta.persistence.*;
@Entity
@Table(name = "seats")
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String screenName;
    private String seatNumber;
    private String seatType;

    public Seat(){

    }
    public Seat(String screenName,String seatNumber,String seatType){
        this.screenName = screenName;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }

    public String getScreenName() {
        return screenName;
    }

    public Long getId() {
        return id;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getSeatType() {
        return seatType;
    }

    public void setSeatType(String seatType) {
        this.seatType = seatType;
    }
}
