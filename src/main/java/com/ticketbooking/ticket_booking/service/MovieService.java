package com.ticketbooking.ticket_booking.service;
import com.ticketbooking.ticket_booking.dto.CreateMovieRequest;
import com.ticketbooking.ticket_booking.dto.UpdateMovieRequest;
import com.ticketbooking.ticket_booking.exception.ResourceNotFoundException;
import com.ticketbooking.ticket_booking.entity.Movie;
import com.ticketbooking.ticket_booking.repository.MovieRepository;
import com.ticketbooking.ticket_booking.dto.MovieResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public MovieResponse createMovie(CreateMovieRequest movieRequest){
        Movie movie = new Movie(
                movieRequest.getTitle(),
                movieRequest.getDurationMinutes(),
                movieRequest.getLanguage()
        );
        Movie savedMovie = movieRepository.save(movie);

        MovieResponse movieResponse = new MovieResponse(
                savedMovie.getId(),
                savedMovie.getTitle(),
                savedMovie.getDurationMinutes(),
                savedMovie.getLanguage()
        );
        return  movieResponse;
    }
    public List<MovieResponse> getAllMovies() {

        return movieRepository.findAll()
                .stream()
                .map(movie -> new MovieResponse(
                        movie.getId(),
                        movie.getTitle(),
                        movie.getDurationMinutes(),
                        movie.getLanguage()
                ))
                .toList();
    }
    public MovieResponse getMovieById(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Movie is not found with id:"+id));
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getDurationMinutes(),
                movie.getLanguage()
        );
    }
    public MovieResponse updateMovie(Long id, UpdateMovieRequest request){
        Movie movie = movieRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Movie is not found with id:"+id));
        movie.setTitle(request.getTitle());
        movie.setDurationMinutes(request.getDurationMinutes());
        movie.setLanguage(request.getLanguage());
        Movie updateMovie = movieRepository.save(movie);
        return new MovieResponse(
                updateMovie.getId(),
                updateMovie.getTitle(),
                updateMovie.getDurationMinutes(),
                updateMovie.getLanguage()
        );


    }
    public void deleteMovie(Long id) {
        Movie movie = movieRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Movie is not found with id:"+id));
        movieRepository.deleteById(id);

    }




}
