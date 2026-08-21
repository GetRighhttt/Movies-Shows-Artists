package com.example.movietvartist.di.core.data

import com.example.movietvartist.di.actor.ActorSubComponent
import com.example.movietvartist.di.movie.MovieSubComponent
import com.example.movietvartist.di.tvshow.TvShowSubComponent

interface Injector {

    fun createMovieSubComponent(): MovieSubComponent
    fun createTvShowSubComponent(): TvShowSubComponent
    fun createActorSubComponent(): ActorSubComponent
}
