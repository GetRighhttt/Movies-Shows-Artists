package com.example.movietvartist.domain.repository

import com.example.movietvartist.data.model.tvshow.TvShow

interface TvShowRepository {

    suspend fun getTvShows(): List<TvShow>
    suspend fun updateTvShows(): List<TvShow>

}
