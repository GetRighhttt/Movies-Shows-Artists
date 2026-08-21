package com.example.movietvartist.data.repositoryimpl.cache.tvshow

import com.example.movietvartist.data.model.tvshow.TvShow

class TvShowCacheImpl : TvShowCacheDataSource {
    private var tvShowList = ArrayList<TvShow>()

    override suspend fun getTvShowsFromCache(): List<TvShow> {
        return tvShowList
    }

    override suspend fun saveTvShowsToCache(tvShows: List<TvShow>) {
        tvShowList.clear()
        tvShowList = ArrayList(tvShows)
    }
}