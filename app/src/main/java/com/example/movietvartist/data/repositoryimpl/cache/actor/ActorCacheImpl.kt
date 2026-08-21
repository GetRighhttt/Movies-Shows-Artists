package com.example.movietvartist.data.repositoryimpl.cache.actor

import com.example.movietvartist.data.model.actors.Actor

class ActorCacheImpl : ActorCacheDataSource {
    private var actorList = ArrayList<Actor>()

    override suspend fun getActorFromCache(): List<Actor> {
        return actorList
    }

    override suspend fun saveActorToCache(actors: List<Actor>) {
        actorList.clear()
        actorList = ArrayList(actors)
    }
}