package com.example.movietvartist.domain.updateusecase

import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.domain.repository.MovieRepository

class UpdateMoviesUseCase(private val movieRepository: MovieRepository) {

    suspend fun execute():List<Movie> = movieRepository.updateMovies()
}
