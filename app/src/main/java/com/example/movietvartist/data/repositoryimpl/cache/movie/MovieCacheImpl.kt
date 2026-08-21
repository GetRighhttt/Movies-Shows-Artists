package com.example.movietvartist.data.repositoryimpl.cache.movie

import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.data.repositoryimpl.cache.movie.MovieCacheDataSource

class MovieCacheImpl: MovieCacheDataSource {

    private var movieList = ArrayList<Movie>()
    override suspend fun getMoviesFromCache(): List<Movie> {
        return movieList
    }

    override suspend fun saveMoviesToCache(movies: List<Movie>) {
        movieList.clear()
        movieList = ArrayList(movies)
    }
}