package org.example.ex_03.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Movie {

    private String movieId;
    private String title;
    private String genre;
    private double rating;

}
