package com.movies.search.controller;

import com.movies.search.dto.FilmRequestDto;
import com.movies.search.dto.FilmResponseDto;
import org.springframework.web.bind.annotation.*;
import com.movies.search.service.FilmService;

import java.util.List;


@RestController
@RequestMapping("/api/films")

public class FilmController {
private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }
    @PostMapping()

        public FilmResponseDto createFilm(@RequestBody FilmRequestDto request) {
            return filmService.createFilm(request);
    }

     @GetMapping
    public List<FilmResponseDto> getAllFilms() {
        return filmService.getAllFilms();


    }


    @GetMapping("/{id}")
    public FilmResponseDto getFilmById(@PathVariable long id) {
        return filmService.getFilmById(id);

    }

    @PutMapping("/{id}")
    public FilmResponseDto updateFilm(
            @PathVariable Long id,
            @RequestBody FilmRequestDto request
    ) {
       return filmService.updateFilm(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteFilm(@PathVariable long id) {
        filmService.deleteFilm(id);
    }

    @GetMapping("/sorted-by-year")
    public List<FilmResponseDto> getAllFilmsSortedByYear() {
        return filmService.getAllFilmsSortedByYear();
    }



}
