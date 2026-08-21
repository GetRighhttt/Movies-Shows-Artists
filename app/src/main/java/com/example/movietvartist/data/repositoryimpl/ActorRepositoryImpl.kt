package com.example.movietvartist.data.repositoryimpl

import android.util.Log
import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.data.repositoryimpl.cache.actor.ActorCacheDataSource
import com.example.movietvartist.data.repositoryimpl.local.actor.ActorLocalDataSource
import com.example.movietvartist.data.repositoryimpl.remote.actor.ActorRemoteDataSource
import com.example.movietvartist.domain.repository.ActorRepository

class ActorRepositoryImpl(
    private val actorRemoteDataSource: ActorRemoteDataSource,
    private val actorLocalDataSource: ActorLocalDataSource,
    private val actorCacheDataSource: ActorCacheDataSource
) : ActorRepository {

    override suspend fun getActors(): List<Actor> = getActorsFromCache()

    override suspend fun updateActors(): List<Actor> {
        val freshActors = getActorsFromApi()
        if (freshActors.isNullOrEmpty()) {
            Log.w(TAG, "Artist refresh returned no data; keeping the last successful list")
            return getActorsFromCache()
        }

        actorLocalDataSource.clearAll()
        actorLocalDataSource.saveActorsToDB(freshActors)
        actorCacheDataSource.saveActorToCache(freshActors)
        return freshActors
    }

    private suspend fun getActorsFromApi(): List<Actor>? {
        return try {
            val response = actorRemoteDataSource.getActors()
            if (!response.isSuccessful) {
                Log.w(TAG, "Artist request failed with HTTP ${response.code()}")
                null
            } else {
                response.body()?.actors
            }
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to load artists from the network", exception)
            null
        }
    }

    private suspend fun getActorsFromDB(): List<Actor> {
        val storedActors = try {
            actorLocalDataSource.getActorsFromDB()
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to read artists from the database", exception)
            emptyList()
        }

        if (storedActors.isNotEmpty()) {
            return storedActors
        }

        val remoteActors = getActorsFromApi().orEmpty()
        if (remoteActors.isNotEmpty()) {
            actorLocalDataSource.saveActorsToDB(remoteActors)
        }
        return remoteActors
    }

    private suspend fun getActorsFromCache(): List<Actor> {
        val cachedActors = try {
            actorCacheDataSource.getActorFromCache()
        } catch (exception: Exception) {
            Log.w(TAG, "Unable to read artists from the in-memory cache", exception)
            emptyList()
        }

        if (cachedActors.isNotEmpty()) {
            return cachedActors
        }

        val storedActors = getActorsFromDB()
        if (storedActors.isNotEmpty()) {
            actorCacheDataSource.saveActorToCache(storedActors)
        }
        return storedActors
    }

    private companion object {
        const val TAG = "ActorRepository"
    }
}
