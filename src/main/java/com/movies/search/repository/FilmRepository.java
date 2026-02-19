package com.movies.search.repository;

import com.movies.search.dto.FilmResponseDto;
import com.movies.search.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmRepository extends JpaRepository <Film,Long>{

}
