package com.example.movietvartist.data.repositoryimpl.remote.tvshow

import com.example.movietvartist.data.model.tvshow.TvShowList
import retrofit2.Response

interface TvShowRemoteDataSource {
  suspend fun getTvShows(): Response<TvShowList>
}