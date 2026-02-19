package com.movies.search.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FilmRequestDto {


    private String title;

    private String description;

    private int year;

    private String genre;

    private int rating;

    public FilmRequestDto() {
    }


}