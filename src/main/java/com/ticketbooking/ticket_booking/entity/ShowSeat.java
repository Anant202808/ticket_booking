package com.ticketbooking.ticket_booking.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "show_seats")

public class ShowSeat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "show_id")
    private Show show;
    @ManyToOne
    @JoinColumn(name = "seat_id")
    private Seat seat;
    private String status;
    private Long heldBy;
    private LocalDateTime heldUntil;
    @Version
    private Long version;


    public ShowSeat(){

    }
    public ShowSeat(Seat seat,Show show,String status,Long heldBy,LocalDateTime heldUntil){
        this.seat = seat;
        this.show = show;
        this.status = status;
        this.heldBy = heldBy;
        this.heldUntil = heldUntil;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getHeldUntil() {
        return heldUntil;
    }

    public void setHeldUntil(LocalDateTime heldUntil) {
        this.heldUntil = heldUntil;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public Long getHeldBy() {
        return heldBy;
    }

    public void setHeldBy(Long heldBy) {
        this.heldBy = heldBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getVersion() {
        return version;
    }



}
