package com.example.movietvartist.data.repositoryimpl

import android.util.Log
import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.data.repositoryimpl.cache.movie.MovieCacheDataSource
import com.example.movietvartist.data.repositoryimpl.local.movie.MovieLocalDataSource
import com.example.movietvartist.data.repositoryimpl.remote.movie.MovieRemoteDataSource
import com.example.movietvartist.domain.repository.MovieRepository

class MovieRepositoryImpl(
    private val movieRemoteDataSource: MovieRemoteDataSource,
    private val movieLocalDataSource: MovieLocalDataSource,
    private val movieCacheDataSource: MovieCacheDataSource
) : MovieRepository {

    override suspend fun getMovies(): List<Movie> = getMoviesFromCache()

    override suspend fun updateMovies(): List<Movie> {
        val freshMovies = getMoviesFromApi()
        if (freshMovies.isNullOrEmpty()) {
            Log.w(TAG, "Movie refresh returned no data; keeping the last successful list")
            return getMoviesFromCache()
        }

        movieLocalDataSource.clearAll()
        movieLocalDataSource.saveMoviesToDB(freshMovies)
        movieCacheDataSource.saveMoviesToCache(freshMovies)
        return freshMovies
    }

    private suspend fun getMoviesFromApi(): List<Movie>? {
        return try {
            val response = movieRemoteDataSource.getMovies()
            if (!response.isSuccessful) {
                Log.w(TAG, "Movie request failed with HTTP ${response.code()}")
                null
            } else {
                response.body()?.movies
            }
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to load movies from the network", exception)
            null
        }
    }

    private suspend fun getMoviesFromDB(): List<Movie> {
        val storedMovies = try {
            movieLocalDataSource.getMoviesFromDB()
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to read movies from the database", exception)
            emptyList()
        }

        if (storedMovies.isNotEmpty()) {
            return storedMovies
        }

        val remoteMovies = getMoviesFromApi().orEmpty()
        if (remoteMovies.isNotEmpty()) {
            movieLocalDataSource.saveMoviesToDB(remoteMovies)
        }
        return remoteMovies
    }

    private suspend fun getMoviesFromCache(): List<Movie> {
        val cachedMovies = try {
            movieCacheDataSource.getMoviesFromCache()
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to read movies from the in-memory cache", exception)
            emptyList()
        }

        if (cachedMovies.isNotEmpty()) {
            return cachedMovies
        }

        val storedMovies = getMoviesFromDB()
        if (storedMovies.isNotEmpty()) {
            movieCacheDataSource.saveMoviesToCache(storedMovies)
        }
        return storedMovies
    }

    private companion object {
        const val TAG = "MovieRepository"
    }
}
