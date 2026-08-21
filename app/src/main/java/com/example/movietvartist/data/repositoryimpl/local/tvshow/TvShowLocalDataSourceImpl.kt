package com.example.movietvartist.data.repositoryimpl.local.tvshow

import com.example.movietvartist.data.database.dao.TvShowDao
import com.example.movietvartist.data.model.tvshow.TvShow

class TvShowLocalDataSourceImpl(private val tvShowDao: TvShowDao)
    : TvShowLocalDataSource {
    override suspend fun getTvShowsFromDB(): List<TvShow> {
        return tvShowDao.getAllTvShows()
    }

    override suspend fun saveTvShowsToDB(tvShows: List<TvShow>) {
        tvShowDao.saveTvShows(tvShows)
    }

    override suspend fun clearAll() {
        tvShowDao.deleteAllTvShows()
    }
}
