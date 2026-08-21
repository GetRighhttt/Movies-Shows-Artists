package com.example.movietvartist.di.core.data

import com.example.movietvartist.data.api.APIService
import com.example.movietvartist.data.repositoryimpl.remote.actor.ActorRemoteDataSource
import com.example.movietvartist.data.repositoryimpl.remote.actor.ActorRemoteDataSourceImpl
import com.example.movietvartist.data.repositoryimpl.remote.movie.MovieRemoteDataSource
import com.example.movietvartist.data.repositoryimpl.remote.movie.MovieRemoteDataSourceImpl
import com.example.movietvartist.data.repositoryimpl.remote.tvshow.TvShowRemoteDataSource
import com.example.movietvartist.data.repositoryimpl.remote.tvshow.TvShowRemoteDataSourceImpl
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class RemoteDataModule(
    private val apiKey: String
) {

    @Singleton
    @Provides
    fun provideMovieRemoteDataSource(apiService: APIService): MovieRemoteDataSource {
        return MovieRemoteDataSourceImpl(apiService, apiKey)
    }


    @Singleton
    @Provides
    fun provideTvShowRemoteDataSource(apiService: APIService): TvShowRemoteDataSource {
        return TvShowRemoteDataSourceImpl(apiService, apiKey)
    }

    @Singleton
    @Provides
    fun provideActorRemoteDataSource(apiService: APIService): ActorRemoteDataSource {
        return ActorRemoteDataSourceImpl(apiService, apiKey)
    }
}


