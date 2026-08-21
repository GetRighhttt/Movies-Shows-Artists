package com.example.movietvartist.presentation.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.movietvartist.domain.updateusecase.UpdateMoviesUseCase
import com.example.movietvartist.domain.usecase.MovieUseCase

class MovieViewModel(
    private val getMoviesUseCase: MovieUseCase,
    private val updateMoviesUseCase: UpdateMoviesUseCase
) : ViewModel() {

    fun getMovies() = liveData {
        emit(getMoviesUseCase.execute())
    }

    fun updateMovies() = liveData {
        emit(updateMoviesUseCase.execute())
    }
}
