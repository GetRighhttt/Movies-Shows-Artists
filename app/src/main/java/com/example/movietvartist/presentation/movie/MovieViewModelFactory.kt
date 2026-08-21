package com.example.movietvartist.presentation.movie

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.movietvartist.domain.updateusecase.UpdateMoviesUseCase
import com.example.movietvartist.domain.usecase.MovieUseCase

class MovieViewModelFactory(
    private val getMoviesUseCase: MovieUseCase,
    private val updateMoviesUseCase: UpdateMoviesUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T = requireNotNull(
        modelClass.cast(MovieViewModel(getMoviesUseCase, updateMoviesUseCase))
    )
}
