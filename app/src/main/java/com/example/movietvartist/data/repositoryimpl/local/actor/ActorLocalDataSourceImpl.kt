package com.example.movietvartist.data.repositoryimpl.local.actor

import com.example.movietvartist.data.database.dao.ActorDao
import com.example.movietvartist.data.model.actors.Actor

class ActorLocalDataSourceImpl(private val actorDao: ActorDao)
    : ActorLocalDataSource {

    override suspend fun getActorsFromDB(): List<Actor> {
        return actorDao.getAllActors()
    }

    override suspend fun saveActorsToDB(actors: List<Actor>) {
        actorDao.saveActors(actors)
    }

    override suspend fun clearAll() {
        actorDao.deleteAllActors()
    }
}
