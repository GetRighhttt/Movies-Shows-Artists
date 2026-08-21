package com.example.movietvartist.domain.usecase

import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.domain.repository.ActorRepository

class ActorUseCase(private val actorRepository: ActorRepository) {

    suspend fun execute():List<Actor> = actorRepository.getActors()
}
