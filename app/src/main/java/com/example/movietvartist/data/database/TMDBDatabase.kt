package com.example.movietvartist.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.movietvartist.data.database.dao.ActorDao
import com.example.movietvartist.data.database.dao.MovieDao
import com.example.movietvartist.data.database.dao.TvShowDao
import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.data.model.tvshow.TvShow

@Database(entities = [Movie::class, TvShow::class, Actor::class],
version = 2, exportSchema = false)
abstract class TMDBDatabase: RoomDatabase() {

    abstract  fun movieDao(): MovieDao
    abstract fun tvShowDao(): TvShowDao
    abstract fun actorDao(): ActorDao
}