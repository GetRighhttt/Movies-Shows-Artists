package com.example.movietvartist.data.repositoryimpl.remote.tvshow

import com.example.movietvartist.data.api.APIService
import com.example.movietvartist.data.model.tvshow.TvShowList
import com.example.movietvartist.data.repositoryimpl.remote.tvshow.TvShowRemoteDataSource
import retrofit2.Response

class TvShowRemoteDataSourceImpl(
    private val apiService: APIService,
    private val apiKey: String
    ): TvShowRemoteDataSource {
    override suspend fun getTvShows(): Response<TvShowList> = apiService.getTvShows(apiKey)
}