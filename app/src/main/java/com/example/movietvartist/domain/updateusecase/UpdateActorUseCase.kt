package com.example.movietvartist.domain.updateusecase

import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.domain.repository.ActorRepository


class UpdateActorUseCase(private val actorRepository: ActorRepository) {
    suspend fun execute(): List<Actor> = actorRepository.updateActors()
}
