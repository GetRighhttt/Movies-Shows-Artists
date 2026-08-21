package com.example.movietvartist.data.repositoryimpl

import android.util.Log
import com.example.movietvartist.data.model.tvshow.TvShow
import com.example.movietvartist.data.repositoryimpl.cache.tvshow.TvShowCacheDataSource
import com.example.movietvartist.data.repositoryimpl.local.tvshow.TvShowLocalDataSource
import com.example.movietvartist.data.repositoryimpl.remote.tvshow.TvShowRemoteDataSource
import com.example.movietvartist.domain.repository.TvShowRepository

class TvShowRepositoryImpl(
    private val tvShowRemoteDataSource: TvShowRemoteDataSource,
    private val tvShowLocalDataSource: TvShowLocalDataSource,
    private val tvShowCacheDataSource: TvShowCacheDataSource
) : TvShowRepository {

    override suspend fun getTvShows(): List<TvShow> = getTvShowsFromCache()

    override suspend fun updateTvShows(): List<TvShow> {
        val freshShows = getTvShowsFromApi()
        if (freshShows.isNullOrEmpty()) {
            Log.w(TAG, "Show refresh returned no data; keeping the last successful list")
            return getTvShowsFromCache()
        }

        tvShowLocalDataSource.clearAll()
        tvShowLocalDataSource.saveTvShowsToDB(freshShows)
        tvShowCacheDataSource.saveTvShowsToCache(freshShows)
        return freshShows
    }

    private suspend fun getTvShowsFromApi(): List<TvShow>? {
        return try {
            val response = tvShowRemoteDataSource.getTvShows()
            if (!response.isSuccessful) {
                Log.w(TAG, "Show request failed with HTTP ${response.code()}")
                null
            } else {
                response.body()?.tvShows
            }
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to load shows from the network", exception)
            null
        }
    }

    private suspend fun getTvShowsFromDB(): List<TvShow> {
        val storedShows = try {
            tvShowLocalDataSource.getTvShowsFromDB()
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to read shows from the database", exception)
            emptyList()
        }

        if (storedShows.isNotEmpty()) {
            return storedShows
        }

        val remoteShows = getTvShowsFromApi().orEmpty()
        if (remoteShows.isNotEmpty()) {
            tvShowLocalDataSource.saveTvShowsToDB(remoteShows)
        }
        return remoteShows
    }

    private suspend fun getTvShowsFromCache(): List<TvShow> {
        val cachedShows = try {
            tvShowCacheDataSource.getTvShowsFromCache()
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to read shows from the in-memory cache", exception)
            emptyList()
        }

        if (cachedShows.isNotEmpty()) {
            return cachedShows
        }

        val storedShows = getTvShowsFromDB()
        if (storedShows.isNotEmpty()) {
            tvShowCacheDataSource.saveTvShowsToCache(storedShows)
        }
        return storedShows
    }

    private companion object {
        const val TAG = "TvShowRepository"
    }
}
