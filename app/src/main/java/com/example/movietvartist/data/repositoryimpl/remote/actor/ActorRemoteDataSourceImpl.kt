package com.example.movietvartist.data.repositoryimpl.remote.actor

import com.example.movietvartist.data.api.APIService
import com.example.movietvartist.data.model.actors.ActorsList
import retrofit2.Response


class ActorRemoteDataSourceImpl(
    private val apiService: APIService,
    private val apiKey: String
    ) : ActorRemoteDataSource {
    override suspend fun getActors(): Response<ActorsList> = apiService.getActors(apiKey)
}