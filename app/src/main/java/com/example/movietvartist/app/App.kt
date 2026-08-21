package com.example.movietvartist.app

import android.app.Application
import com.example.movietvartist.BuildConfig
import com.example.movietvartist.di.actor.ActorSubComponent
import com.example.movietvartist.di.core.data.Injector
import com.example.movietvartist.di.core.data.NetworkModule
import com.example.movietvartist.di.core.data.RemoteDataModule
import com.example.movietvartist.di.core.data.app.AppComponent
import com.example.movietvartist.di.core.data.app.AppModule
import com.example.movietvartist.di.core.data.app.DaggerAppComponent
import com.example.movietvartist.di.movie.MovieSubComponent
import com.example.movietvartist.di.tvshow.TvShowSubComponent

class App : Application(), Injector {

    private lateinit var appComponent: AppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.builder()
            .appModule(AppModule(applicationContext))
            .networkModule(NetworkModule(BuildConfig.BASE_URL))
            .remoteDataModule(RemoteDataModule(BuildConfig.API_KEY))
            .build()
    }

    override fun createMovieSubComponent(): MovieSubComponent =
        appComponent.movieSubComponent().create()

    override fun createTvShowSubComponent(): TvShowSubComponent =
        appComponent.tvShowSubComponent().create()

    override fun createActorSubComponent(): ActorSubComponent =
        appComponent.actorSubComponent().create()
}
