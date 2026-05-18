package org.example.ex_03.controller;

import org.example.ex_03.model.Movie;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {

    private List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie("M001","Inception","Sci-Fi",8.8));
        movies.add(new Movie("M002","Parasite","Drama",8.6));
        movies.add(new Movie("M003","Interstellar","Sci-Fi",8.7));
    }

    // Tình huống A: Xem chi tiết theo ID
    @GetMapping("/{movieId}")
    public Movie getMovieById(
            @PathVariable String movieId) {

        return movies.stream()
                .filter(m -> m.getMovieId().equals(movieId))
                .findFirst()
                .orElse(null);
    }

    // Tình huống B: Lọc theo thể loại
    @GetMapping
    public List<Movie> getMoviesByGenre(
            @RequestParam String genre) {

        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
}