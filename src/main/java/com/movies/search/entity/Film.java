package com.movies.search.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.autoconfigure.web.WebProperties;
@Setter
@Getter
@Entity
public class Film {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private long id;

    private String title;

    private String description;

    private int year;

    private String genre;

    private int rating;




}

