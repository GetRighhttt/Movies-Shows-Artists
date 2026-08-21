package com.example.movietvartist.domain.updateusecase

import com.example.movietvartist.data.model.tvshow.TvShow
import com.example.movietvartist.domain.repository.TvShowRepository

class UpdateTvShowUseCase(private val tvShowRepository: TvShowRepository) {
    suspend fun execute():List<TvShow> = tvShowRepository.updateTvShows()
}
