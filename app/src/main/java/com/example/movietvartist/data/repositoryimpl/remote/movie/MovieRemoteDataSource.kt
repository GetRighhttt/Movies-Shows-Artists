package com.example.movietvartist.data.repositoryimpl.remote.movie

import com.example.movietvartist.data.model.movie.MovieList
import retrofit2.Response

interface MovieRemoteDataSource {
    suspend fun getMovies(): Response<MovieList>
}