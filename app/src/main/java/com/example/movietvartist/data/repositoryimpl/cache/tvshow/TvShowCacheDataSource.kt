package com.example.movietvartist.data.repositoryimpl.cache.tvshow

import com.example.movietvartist.data.model.tvshow.TvShow

interface TvShowCacheDataSource {
    suspend fun getTvShowsFromCache():List<TvShow>
    suspend fun saveTvShowsToCache(tvShows: List<TvShow>)
}