package com.example.movietvartist.domain.usecase

import com.example.movietvartist.data.model.tvshow.TvShow
import com.example.movietvartist.domain.repository.TvShowRepository

class TvShowUseCase(private val tvShowRepository: TvShowRepository) {
    suspend fun execute():List<TvShow> = tvShowRepository.getTvShows()
}
