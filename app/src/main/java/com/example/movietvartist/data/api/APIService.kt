package com.example.movietvartist.data.api

import com.example.movietvartist.data.model.actors.ActorsList
import com.example.movietvartist.data.model.movie.MovieList
import com.example.movietvartist.data.model.tvshow.TvShowList
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface APIService {

    @GET("3/movie/now_playing")
    suspend fun getMovies(
        @Query(
            "api_key"
        ) apiKey: String
    ): Response<MovieList>

    @GET("3/tv/on_the_air")
    suspend fun getTvShows(
        @Query(
            "api_key"
        ) apiKey: String
    ): Response<TvShowList>

    @GET("3/person/popular")
    suspend fun getActors(
        @Query(
            "api_key"
        ) apiKey: String
    ): Response<ActorsList>
}
