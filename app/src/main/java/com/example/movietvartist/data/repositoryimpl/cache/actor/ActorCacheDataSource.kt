package com.example.movietvartist.data.repositoryimpl.cache.actor

import com.example.movietvartist.data.model.actors.Actor

interface ActorCacheDataSource {
    suspend fun getActorFromCache():List<Actor>
    suspend fun saveActorToCache(actors: List<Actor>)
}