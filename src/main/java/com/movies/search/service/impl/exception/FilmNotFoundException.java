package com.movies.search.service.impl.exception;

public class FilmNotFoundException extends RuntimeException {
    public FilmNotFoundException(long id) {
        super("Фильм с id " + id + " не найден? Ну ты и ЛОХ ");
    }

}
