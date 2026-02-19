package com.movies.search.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.movies.search.dto.FilmRequestDto;
import com.movies.search.dto.FilmResponseDto;
import com.movies.search.entity.Film;
import com.movies.search.service.impl.exception.FilmNotFoundException;
import com.movies.search.repository.FilmRepository;

import com.movies.search.service.impl.FilmServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class FilmServiceTest {

    @Mock
    private FilmRepository filmRepository;

    private FilmServiceImpl filmService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        filmService = new FilmServiceImpl(filmRepository);
    }

    @Test
    void testCreateFilm() {
        FilmRequestDto request = new FilmRequestDto();
        request.setTitle("Nikita");
        request.setDescription("Dreams of freedom");
        request.setYear(2002);
        request.setGenre("jail");
        request.setRating(56);

        Film savedFilm = new Film();
        savedFilm.setId(1L);
        savedFilm.setTitle(request.getTitle());
        savedFilm.setDescription(request.getDescription());
        savedFilm.setYear(request.getYear());
        savedFilm.setGenre(request.getGenre());
        savedFilm.setRating(request.getRating());

        when(filmRepository.save(any(Film.class))).thenReturn(savedFilm);

        FilmResponseDto result = filmService.createFilm(request);

        assertNotNull(result);
        assertEquals("Nikita", result.getTitle());
        assertEquals("Dreams of freedom", result.getDescription());
        assertEquals(2002, result.getYear());
        assertEquals("jail", result.getGenre());
        assertEquals(56, result.getRating());

        verify(filmRepository, times(1)).save(any(Film.class));
    }

    @Test
    void testGetFilmByIdSuccess() {
        Film film = new Film();
        film.setId(1L);
        film.setTitle("KillBlack");
        film.setDescription("Fun");
        film.setYear(1922);
        film.setGenre("War");
        film.setRating(100);

        when(filmRepository.findById(1L)).thenReturn(Optional.of(film));

        FilmResponseDto result = filmService.getFilmById(1L);

        assertNotNull(result);
        assertEquals("KillBlack", result.getTitle());
        assertEquals("Fun", result.getDescription());
        assertEquals(1922, result.getYear());
        assertEquals("War", result.getGenre());
        assertEquals(100, result.getRating());
    }

    @Test
    void testGetFilmByIdNotFound() {
        when(filmRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(FilmNotFoundException.class, () -> {
            filmService.getFilmById(1L);
        });
    }

    @Test
    void testGetAllFilms() {
        Film film1 = new Film();
        film1.setTitle("Stranger Things");
        film1.setDescription("A group of kids want to kill 01");
        film1.setYear(2016);
        film1.setGenre(" Horror");
        film1.setRating(99);

        Film film2 = new Film();
        film2.setTitle("Nazar");
        film2.setDescription("Snowboarding");
        film2.setYear(2026);
        film2.setGenre("comedy");
        film2.setRating(88);

        List<Film> films = Arrays.asList(film1, film2);
        when(filmRepository.findAll()).thenReturn(films);

        List<FilmResponseDto> result = filmService.getAllFilms();

        assertEquals(2, result.size());
        assertEquals("Stranger Things", result.get(0).getTitle());
        assertEquals("A group of kids want to kill 01", result.get(0).getDescription());
        assertEquals("Nazar", result.get(1).getTitle());
        assertEquals("Snowboarding", result.get(1).getDescription());
    }
}
