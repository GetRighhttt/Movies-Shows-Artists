package com.example.movietvartist.di.core.data

import com.example.movietvartist.data.repositoryimpl.cache.actor.ActorCacheDataSource
import com.example.movietvartist.data.repositoryimpl.cache.actor.ActorCacheImpl
import com.example.movietvartist.data.repositoryimpl.cache.movie.MovieCacheDataSource
import com.example.movietvartist.data.repositoryimpl.cache.movie.MovieCacheImpl
import com.example.movietvartist.data.repositoryimpl.cache.tvshow.TvShowCacheDataSource
import com.example.movietvartist.data.repositoryimpl.cache.tvshow.TvShowCacheImpl
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class CacheModule {

    @Singleton
    @Provides
    fun provideMovieCacheDataSource(): MovieCacheDataSource {
        return MovieCacheImpl()
    }

    @Singleton
    @Provides
    fun provideTvShowCacheDataSource(): TvShowCacheDataSource {
        return TvShowCacheImpl()
    }

    @Singleton
    @Provides
    fun provideActorCacheDataSource(): ActorCacheDataSource {
        return ActorCacheImpl()
    }


}
