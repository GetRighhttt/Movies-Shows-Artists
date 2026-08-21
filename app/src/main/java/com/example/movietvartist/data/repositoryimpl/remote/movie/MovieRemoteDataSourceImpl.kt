package com.example.movietvartist.data.repositoryimpl.remote.movie

import com.example.movietvartist.data.api.APIService
import com.example.movietvartist.data.model.movie.MovieList
import com.example.movietvartist.data.repositoryimpl.remote.movie.MovieRemoteDataSource
import retrofit2.Response

class MovieRemoteDataSourceImpl(
    private val apiService: APIService,
    private val apiKey: String
    ) : MovieRemoteDataSource {
    override suspend fun getMovies(): Response<MovieList> = apiService.getMovies(apiKey)
}