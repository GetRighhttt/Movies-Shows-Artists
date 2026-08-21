package com.example.movietvartist.di.core.data.app

import com.example.movietvartist.di.actor.ActorSubComponent
import com.example.movietvartist.di.core.data.*
import com.example.movietvartist.di.core.data.domain.RepositoryModule
import com.example.movietvartist.di.core.data.domain.UseCaseModule
import com.example.movietvartist.di.movie.MovieSubComponent
import com.example.movietvartist.di.tvshow.TvShowSubComponent
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AppModule::class,
        NetworkModule::class,
        DatabaseModule::class,
        UseCaseModule::class,
        RepositoryModule::class,
        RemoteDataModule::class,
        LocalModule::class,
        CacheModule::class]
)
interface AppComponent {
    fun movieSubComponent(): MovieSubComponent.Factory
    fun tvShowSubComponent(): TvShowSubComponent.Factory
    fun actorSubComponent(): ActorSubComponent.Factory
}
