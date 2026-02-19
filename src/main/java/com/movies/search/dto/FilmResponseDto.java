package com.movies.search.dto;

import com.movies.search.entity.Film;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class FilmResponseDto {

    private Long id;

    private String title;

    private String description;

    private int year;

    private String genre;

    private int rating;

    public FilmResponseDto(Film film) {
        this.id = film.getId();
        this.title = film.getTitle();
        this.description = film.getDescription();
        this.year = film.getYear();
        this.genre = film.getGenre();
        this.rating = film.getRating();
    }


}