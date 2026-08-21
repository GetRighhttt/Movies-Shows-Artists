package com.example.movietvartist.di.movie

import com.example.movietvartist.domain.updateusecase.UpdateMoviesUseCase
import com.example.movietvartist.domain.usecase.MovieUseCase
import com.example.movietvartist.presentation.movie.MovieViewModelFactory
import dagger.Module
import dagger.Provides

@Module
class MovieModule {

    @MovieScope
    @Provides
    fun provideMovieViewModelFactory(
        getMovieUseCase: MovieUseCase,
        updateMovieUseCase: UpdateMoviesUseCase
    ): MovieViewModelFactory = MovieViewModelFactory(getMovieUseCase, updateMovieUseCase)
}
