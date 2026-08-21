package com.example.movietvartist.data.repositoryimpl.local.actor

import com.example.movietvartist.data.model.actors.Actor

interface ActorLocalDataSource {
    suspend fun getActorsFromDB(): List<Actor>
    suspend fun saveActorsToDB(actors: List<Actor>)
    suspend fun clearAll()
}
