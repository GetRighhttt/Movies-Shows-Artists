package com.example.movietvartist.domain.repository

import com.example.movietvartist.data.model.movie.Movie

interface MovieRepository {

    suspend fun getMovies(): List<Movie>
    suspend fun updateMovies(): List<Movie>

}
