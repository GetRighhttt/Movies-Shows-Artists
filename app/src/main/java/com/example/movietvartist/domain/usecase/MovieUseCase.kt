package com.example.movietvartist.domain.usecase

import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.domain.repository.MovieRepository

class MovieUseCase(private val movieRepository: MovieRepository) {
    suspend fun execute(): List<Movie> = movieRepository.getMovies()
}
