package com.example.movietvartist.domain.repository

import com.example.movietvartist.data.model.actors.Actor

interface ActorRepository {

    suspend fun getActors(): List<Actor>
    suspend fun updateActors(): List<Actor>

}
