package com.example.movietvartist.presentation.tvshow

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.movietvartist.domain.updateusecase.UpdateTvShowUseCase
import com.example.movietvartist.domain.usecase.TvShowUseCase

class TvShowViewModelFactory(
    private val getTvShowsUseCase: TvShowUseCase,
    private val updateTvShowUseCase: UpdateTvShowUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T = requireNotNull(
        modelClass.cast(TvShowViewModel(getTvShowsUseCase, updateTvShowUseCase))
    )
}
