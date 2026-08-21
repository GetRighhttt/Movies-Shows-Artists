package com.example.movietvartist.presentation.actor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.movietvartist.domain.updateusecase.UpdateActorUseCase
import com.example.movietvartist.domain.usecase.ActorUseCase

class ActorViewModelFactory(
    private val getActorsUseCase: ActorUseCase,
    private val updateActorsUseCase: UpdateActorUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T = requireNotNull(
        modelClass.cast(ActorViewModel(getActorsUseCase, updateActorsUseCase))
    )
}
