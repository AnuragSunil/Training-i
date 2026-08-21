package com.myapp.spring.repository;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.myapp.spring.domain.Movie;

@Repository
@Primary
public class MovieRecommendationRepositoryImpl implements MovieRecommendationRepository{


    private final List<Movie> movies;

   // @Autowired
    public MovieRecommendationRepositoryImpl(@Qualifier("movies2") List<Movie> movies) {
        this.movies = movies;
    }





    @Override
    public List<Movie> recommendations(String movieName) {
      //  transaction.begin()
      return movies.stream().filter(movie -> movie.name().equalsIgnoreCase(movieName))
            .findFirst().map(selectedMovie -> 
                movies.stream().filter(movie -> 
                    movie.genre().equalsIgnoreCase(selectedMovie.genre())).toList())
                    .orElse(List.of());
       
    }

    

}

//Singleton
//Prototype
//Request
//Session
//Application
//WebSocket