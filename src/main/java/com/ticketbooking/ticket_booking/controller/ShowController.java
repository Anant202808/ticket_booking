package com.ticketbooking.ticket_booking.controller;


import com.ticketbooking.ticket_booking.dto.CreateShowRequest;
import com.ticketbooking.ticket_booking.dto.ShowResponse;
import com.ticketbooking.ticket_booking.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {
    private final ShowService showService;
    public ShowController(ShowService showService){
        this.showService = showService;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShowResponse createShow(@Valid @RequestBody CreateShowRequest showRequest){
        return showService.createShow(showRequest);
    }
    @GetMapping
    public List<ShowResponse> getAllShows() {
        return showService.getAllShows();
    }
    @GetMapping("/{id}")
    public ShowResponse getShowsById(@PathVariable Long id){
        return showService.getShowsById(id);
    }

}
