package com.ticketbooking.ticket_booking.service;

import com.ticketbooking.ticket_booking.dto.*;
import com.ticketbooking.ticket_booking.entity.Movie;
import com.ticketbooking.ticket_booking.entity.Seat;
import com.ticketbooking.ticket_booking.entity.Show;
import com.ticketbooking.ticket_booking.entity.ShowSeat;
import com.ticketbooking.ticket_booking.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking.repository.MovieRepository;
import com.ticketbooking.ticket_booking.repository.SeatRepository;
import com.ticketbooking.ticket_booking.repository.ShowRepository;

import com.ticketbooking.ticket_booking.repository.ShowSeatRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ShowService {
    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final SeatRepository seatRepository;
    private final ShowSeatRepository showSeatRepository;
    public ShowService(ShowRepository showRepository, MovieRepository movieRepository,SeatRepository seatRepository,ShowSeatRepository showSeatRepository){
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.seatRepository = seatRepository;
        this.showSeatRepository = showSeatRepository;

    }

    @Transactional
    public ShowResponse createShow(CreateShowRequest createShowRequest){
        Movie movie = movieRepository.findById(createShowRequest.getMovieId()).orElseThrow(()->new ResourceNotFoundException("Movie not found"));
        Show show = new Show(
                createShowRequest.getShowTime(),
                createShowRequest.getScreenName(),
                createShowRequest.getTicketPrice(),
                movie
        );
        Show savedShow = showRepository.save(show);
        List<Seat> seats = seatRepository.findByScreenName(savedShow.getScreenName());
        if (seats.isEmpty()) {
            throw new ResourceNotFoundException("No seats found for this screen");
        }
        List<ShowSeat> showSeats = new ArrayList<>();
        for(Seat seat : seats){
            ShowSeat showSeat = new ShowSeat(
                    seat,
                    savedShow,
                    "AVAILABLE",
                    null,
                    null
            );
            showSeats.add(showSeat);
        }

        showSeatRepository.saveAll(showSeats);
         Long movieId = savedShow.getMovie().getId();
         String movieName = savedShow.getMovie().getTitle();
        return new ShowResponse(
                savedShow.getId(),
                savedShow.getShowTime(),
                savedShow.getScreenName(),
                savedShow.getTicketPrice(),
                movieId,
                movieName
        );

    }
    public List<ShowResponse> getAllShows(){
        List<Show> shows = showRepository.findAll();
        return shows.stream().map(show -> new ShowResponse(
                show.getId(),
                show.getShowTime(),
                show.getScreenName(),
                show.getTicketPrice(),
                show.getMovie().getId(),
                show.getMovie().getTitle()
        )).toList();

    }
    public ShowResponse getShowsById(Long id){
        Show show = showRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Show not found"));
        return new ShowResponse(
                show.getId(),
                show.getShowTime(),
                show.getScreenName(),
                show.getTicketPrice(),
                show.getMovie().getId(),
                show.getMovie().getTitle()
        );

    }
    public List<ShowSeatResponse>  getSeatsByShowId(Long showId){
        showRepository.findById(showId).orElseThrow(()->new ResourceNotFoundException("Show not found"));
        List<ShowSeat> showSeats = showSeatRepository.findByShowId(showId);
        LocalDateTime now = LocalDateTime.now();
        for (ShowSeat showSeat : showSeats){
            if ("HELD".equals(showSeat.getStatus())&&showSeat.getHeldUntil()!=null&&!showSeat.getHeldUntil().isAfter(now)){
                showSeat.setStatus("AVAILABLE");
            }
        }
        return showSeats.stream().map(
                showSeat -> new ShowSeatResponse(
                        showSeat.getSeat().getId(),
                        showSeat.getSeat().getSeatNumber(),
                        showSeat.getSeat().getSeatType(),
                        showSeat.getStatus()
                )
        ).toList();
    }
    @Transactional
    public void holdSeats(Long showId, HoldSeatsRequest request)  {
       Show show =  showRepository.findById(showId).orElseThrow(()->new ResourceNotFoundException("Show not found"));
        List<ShowSeat> showSeats = showSeatRepository.findByShowIdAndSeatIdIn(
                showId,
                request.getSeatIds()
        );
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime heldUntil = now.plusMinutes(5);
        if(showSeats.size()!=request.getSeatIds().size()){
            throw new ResourceNotFoundException("One or more seats not found for this show");
        }
        for (ShowSeat showSeat : showSeats){
            if("BOOKED".equals(showSeat.getStatus())){
                throw new IllegalStateException("Seat is already booked");
            }
            if ("PENDING".equals(showSeat.getStatus())) {
                throw new IllegalStateException("Seat has a pending payment");
            }
            if ("HELD".equals(showSeat.getStatus())) {

                if (showSeat.getHeldUntil() != null &&
                        showSeat.getHeldUntil().isAfter(now)) {
                    throw new IllegalStateException("Seat is already held");
                }

                // Previous hold has expired
                showSeat.setStatus("AVAILABLE");
                showSeat.setHeldBy(null);
                showSeat.setHeldUntil(null);
            }
        }
        for (ShowSeat showSeat : showSeats){
            showSeat.setStatus("HELD");
            showSeat.setHeldBy(request.getUserId());
            showSeat.setHeldUntil(heldUntil);
        }
        showSeatRepository.saveAll(showSeats);



    }
    @Transactional
    public void releaseSeats(Long showId, ReleaseSeatsRequest request){
        showRepository.findById(showId).orElseThrow(()->new ResourceNotFoundException("Show not found"));
        List<ShowSeat> showSeats = showSeatRepository.findByShowIdAndSeatIdIn(showId,request.getSeatIds());
        if(showSeats.size()!=request.getSeatIds().size()){
            throw new ResourceNotFoundException("One or more seats not found for this show");
        }
        for(ShowSeat showSeat : showSeats){
            if(!"HELD".equals(showSeat.getStatus())){
                throw new IllegalStateException("Seat is not currently held");
            }
            if (!request.getUserId().equals(showSeat.getHeldBy())){
                throw new IllegalStateException("You cannot release another user's seat");
            }

        }
        for(ShowSeat showSeat : showSeats){
            showSeat.setStatus("AVAILABLE");
            showSeat.setHeldBy(null);
            showSeat.setHeldUntil(null);
        }

    }
    @Scheduled(fixedRate = 30000)
    @Transactional
    public void releaseExpiredHolds(){
        LocalDateTime now  = LocalDateTime.now();
        List<ShowSeat> expiredSeats = showSeatRepository.findByStatusAndHeldUntilLessThanEqual("HELD",now);
        for (ShowSeat showSeat : expiredSeats){
            showSeat.setStatus("AVAILABLE");
            showSeat.setHeldUntil(null);
            showSeat.setHeldBy(null);
        }

    }

}