    package com.ticketbooking.ticket_booking.controller;
    import com.ticketbooking.ticket_booking.dto.UpdateMovieRequest;
    import com.ticketbooking.ticket_booking.dto.CreateMovieRequest;
    import com.ticketbooking.ticket_booking.dto.MovieResponse;
    import com.ticketbooking.ticket_booking.service.MovieService;
    import jakarta.validation.Valid;
    import org.springframework.http.HttpStatus;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;

    @RestController
    @RequestMapping("/api/movies")
    public class MovieController {
        private final MovieService movieService;

        public MovieController(MovieService movieService){
            this.movieService = movieService;
        }
        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public MovieResponse createMovie(@Valid @RequestBody CreateMovieRequest request){
            return movieService.createMovie(request);
        }
        @GetMapping
        public List<MovieResponse> getAllMovies(){
            return movieService.getAllMovies();

        }
        @GetMapping("/{id}")
        public MovieResponse getMovieById(@PathVariable Long id){
            return movieService.getMovieById(id);
        }
        @PutMapping("/{id}")
        public MovieResponse updateMovie(@PathVariable Long id, @Valid @RequestBody UpdateMovieRequest request){
            return movieService.updateMovie(id,request);
        }
        @DeleteMapping("/{id}")
        public void deleteMovieById(@PathVariable Long id){
            movieService.deleteMovie(id);
        }
    }
