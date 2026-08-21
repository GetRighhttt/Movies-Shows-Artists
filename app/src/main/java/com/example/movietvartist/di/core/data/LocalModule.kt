package com.example.movietvartist.di.core.data

import com.example.movietvartist.data.database.dao.ActorDao
import com.example.movietvartist.data.database.dao.MovieDao
import com.example.movietvartist.data.database.dao.TvShowDao
import com.example.movietvartist.data.repositoryimpl.local.actor.ActorLocalDataSource
import com.example.movietvartist.data.repositoryimpl.local.actor.ActorLocalDataSourceImpl
import com.example.movietvartist.data.repositoryimpl.local.movie.MovieLocalDataSource
import com.example.movietvartist.data.repositoryimpl.local.movie.MovieLocalDataSourceImpl
import com.example.movietvartist.data.repositoryimpl.local.tvshow.TvShowLocalDataSource
import com.example.movietvartist.data.repositoryimpl.local.tvshow.TvShowLocalDataSourceImpl
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class LocalModule {
    @Singleton
    @Provides
    fun provideLocalMovieDataSource(movieDao: MovieDao): MovieLocalDataSource {
        return MovieLocalDataSourceImpl(movieDao)
    }

    @Singleton
    @Provides
    fun provideLocalTvShowDataSource(tvShowDao: TvShowDao): TvShowLocalDataSource {
        return TvShowLocalDataSourceImpl(tvShowDao)
    }

    @Singleton
    @Provides
    fun provideLocalActorDataSource(actorDao: ActorDao): ActorLocalDataSource {
        return ActorLocalDataSourceImpl(actorDao)
    }

}
