package com.movies.search.service;

import com.movies.search.dto.FilmRequestDto;
import com.movies.search.dto.FilmResponseDto;
import com.movies.search.entity.Film;

import java.util.List;
public interface FilmService {

    FilmResponseDto createFilm(FilmRequestDto request);


    FilmResponseDto getFilmById(Long id);



    List<FilmResponseDto> getAllFilms();


    FilmResponseDto updateFilm(Long id, FilmRequestDto request);


    void deleteFilm(Long id);


    List<FilmResponseDto> getAllFilmsSortedByYear();
}
