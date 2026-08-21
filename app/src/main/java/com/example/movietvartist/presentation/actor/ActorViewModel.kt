package com.example.movietvartist.presentation.actor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.movietvartist.domain.updateusecase.UpdateActorUseCase
import com.example.movietvartist.domain.usecase.ActorUseCase

class ActorViewModel(
    private val getActorsUseCase: ActorUseCase,
    private val updateActorsUseCase: UpdateActorUseCase
) : ViewModel() {

    fun getActors() = liveData {
        emit(getActorsUseCase.execute())
    }

    fun updateActors() = liveData {
        emit(updateActorsUseCase.execute())
    }
}
