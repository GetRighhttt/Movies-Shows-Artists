package com.example.movietvartist.di.core.data

import android.content.Context
import androidx.room.Room
import com.example.movietvartist.data.database.TMDBDatabase
import com.example.movietvartist.data.database.dao.ActorDao
import com.example.movietvartist.data.database.dao.MovieDao
import com.example.movietvartist.data.database.dao.TvShowDao
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {
    @Singleton
    @Provides
    fun provideDatabase(context: Context): TMDBDatabase {
        return Room.databaseBuilder(
            context,
            TMDBDatabase::class.java, "Webclient"
        )
            .build()
    }

    @Singleton
    @Provides
    fun provideMovieDao(tmdbDatabase: TMDBDatabase): MovieDao {
        return tmdbDatabase.movieDao()
    }

    @Singleton
    @Provides
    fun provideTvShowDao(tmdbDatabase: TMDBDatabase): TvShowDao {
        return tmdbDatabase.tvShowDao()
    }

    @Singleton
    @Provides
    fun provideActorDao(tmdbDatabase: TMDBDatabase): ActorDao {
        return tmdbDatabase.actorDao()
    }
}
