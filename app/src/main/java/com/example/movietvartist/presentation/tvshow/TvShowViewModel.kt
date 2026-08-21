package com.example.movietvartist.presentation.tvshow

import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import com.example.movietvartist.domain.updateusecase.UpdateTvShowUseCase
import com.example.movietvartist.domain.usecase.TvShowUseCase

class TvShowViewModel(
    private val getTvShowUseCase: TvShowUseCase,
    private val updateTvShowUseCase: UpdateTvShowUseCase
) : ViewModel() {

    fun getTvShows() = liveData {
        emit(getTvShowUseCase.execute())
    }

    fun updateTvShows() = liveData {
        emit(updateTvShowUseCase.execute())
    }
}
