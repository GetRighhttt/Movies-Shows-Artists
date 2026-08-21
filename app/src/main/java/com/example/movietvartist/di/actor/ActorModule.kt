package com.example.movietvartist.di.actor

import com.example.movietvartist.domain.updateusecase.UpdateActorUseCase
import com.example.movietvartist.domain.usecase.ActorUseCase
import com.example.movietvartist.presentation.actor.ActorViewModelFactory
import dagger.Module
import dagger.Provides

@Module
class ActorModule {

    @ActorScope
    @Provides
    fun provideActorViewModelFactory(
        getActorUseCase: ActorUseCase,
        updateActorUseCase: UpdateActorUseCase
    ): ActorViewModelFactory = ActorViewModelFactory(getActorUseCase, updateActorUseCase)
}
