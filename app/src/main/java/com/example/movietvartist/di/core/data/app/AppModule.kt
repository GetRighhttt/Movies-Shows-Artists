package com.example.movietvartist.di.core.data.app

import android.content.Context
import com.example.movietvartist.di.actor.ActorSubComponent
import com.example.movietvartist.di.movie.MovieSubComponent
import com.example.movietvartist.di.tvshow.TvShowSubComponent
import dagger.Module
import dagger.Provides
import javax.inject.Singleton


@Module(
    subcomponents = [MovieSubComponent::class,
        TvShowSubComponent::class,
        ActorSubComponent::class]
)
class AppModule(private val context: Context) {

    @Singleton
    @Provides
    fun provideApplicationContext(): Context {
        return context.applicationContext
    }

}
