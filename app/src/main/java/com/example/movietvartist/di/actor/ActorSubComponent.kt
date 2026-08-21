package com.example.movietvartist.di.actor

import com.example.movietvartist.presentation.actor.ActorActivity
import dagger.Subcomponent
import javax.inject.Scope

@ActorScope
@Subcomponent(modules = [ActorModule::class])
interface ActorSubComponent {

    fun inject(actorActivity: ActorActivity)

    @Subcomponent.Factory
    interface Factory{
        fun create(): ActorSubComponent
    }
}
