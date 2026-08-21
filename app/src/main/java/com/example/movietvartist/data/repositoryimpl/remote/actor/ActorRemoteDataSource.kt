package com.example.movietvartist.data.repositoryimpl.remote.actor

import com.example.movietvartist.data.model.actors.ActorsList
import retrofit2.Response

interface ActorRemoteDataSource {
    suspend fun getActors(): Response<ActorsList>
}