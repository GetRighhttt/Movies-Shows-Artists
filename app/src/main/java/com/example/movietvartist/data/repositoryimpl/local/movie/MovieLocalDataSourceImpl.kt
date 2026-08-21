package com.example.movietvartist.data.repositoryimpl.local.movie

import com.example.movietvartist.data.database.dao.MovieDao
import com.example.movietvartist.data.model.movie.Movie

class MovieLocalDataSourceImpl(private val movieDao: MovieDao)
    : MovieLocalDataSource {
    override suspend fun getMoviesFromDB(): List<Movie> {
        return movieDao.getAllMovies()
    }

    override suspend fun saveMoviesToDB(movies: List<Movie>) {
        movieDao.saveMovies(movies)
    }

    override suspend fun clearAll() {
        movieDao.deleteAllMovies()
    }
}
