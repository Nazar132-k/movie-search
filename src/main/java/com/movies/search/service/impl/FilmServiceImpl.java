package com.movies.search.service.impl;


import com.movies.search.dto.FilmRequestDto;
import com.movies.search.dto.FilmResponseDto;
import com.movies.search.entity.Film;
import com.movies.search.service.impl.exception.FilmNotFoundException;
import com.movies.search.repository.FilmRepository;
import com.movies.search.service.FilmService;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class FilmServiceImpl implements  FilmService {

        private final FilmRepository filmRepository;

        public FilmServiceImpl(FilmRepository filmRepository) {
            this.filmRepository = filmRepository;
        }


    @Override
    public FilmResponseDto createFilm(FilmRequestDto request) {
        Film film = new Film();
        film.setTitle(request.getTitle());
        film.setDescription(request.getDescription());
        film.setYear(request.getYear());
        film.setGenre(request.getGenre());
        film.setRating(request.getRating());

        // Сохраняем один раз
        Film savedFilm = filmRepository.save(film);

        // Используем сохраненный объект для DTO
        return new FilmResponseDto(savedFilm);
    }




        @Override
        public FilmResponseDto getFilmById(Long id) {
            Film film=filmRepository.findById(id)
                    .orElseThrow(() -> new FilmNotFoundException(id));
            return new FilmResponseDto(film);
        }

    @Override
    public List<FilmResponseDto> getAllFilms() {
        return filmRepository.findAll().stream() //стрим-> поток
                .map(FilmResponseDto::new)// Каждый фильм в дто потом в лист
                .toList();

    }



    @Override
    public FilmResponseDto updateFilm(Long id, FilmRequestDto request) {
            Film film = filmRepository.findById(id)
                    .orElseThrow(() -> new FilmNotFoundException(id));

            film.setTitle(request.getTitle());
            film.setDescription(request.getDescription());
            film.setYear(request.getYear());
            film.setGenre(request.getGenre());film.setRating(request.getRating());
            film.setRating(request.getRating());

            return new  FilmResponseDto(filmRepository.save(film));

    }

    @Override
    public void deleteFilm(Long id) {
        if (!filmRepository.existsById(id)) {
            throw new FilmNotFoundException(id);
        }
        filmRepository.deleteById(id);
    }



   @Override
    public List<FilmResponseDto> getAllFilmsSortedByYear() {
        return filmRepository.findAll().stream()
                .sorted((f1, f2) -> Integer.compare(f2.getYear(), f1.getYear()))
                .map(FilmResponseDto::new)
                .toList(); // поток-сортровка всего по очереди(от новых к сатрым)
       //compare(f1, f2) → меньшее идёт вперёд
       //compare(f2, f1) → большее идёт вперёд
    }
    //Она не сортирует, а просто говорит, какое число больше
//Integer.compare(10, 5)  // 1
//Integer.compare(5, 10)  // -1
//Integer.compare(7, 7)   // 0
}

