package com.example.movietvartist.presentation.details

import androidx.annotation.ColorRes
import androidx.annotation.StringRes
import com.example.movietvartist.R
import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.data.model.tvshow.TvShow
import java.util.Locale

enum class DetailsType(
    @param:StringRes val eyebrowRes: Int,
    @param:StringRes val toolbarTitleRes: Int,
    @param:StringRes val metadataLabelRes: Int,
    @param:StringRes val metadataFallbackRes: Int,
    @param:StringRes val titleFallbackRes: Int,
    @param:ColorRes val accentColorRes: Int,
    val showsOverview: Boolean
) {
    MOVIE(
        R.string.details_movie_eyebrow,
        R.string.movie_details,
        R.string.release_date,
        R.string.release_date_unknown,
        R.string.untitled_movie,
        R.color.accent,
        true
    ),
    SHOW(
        R.string.details_show_eyebrow,
        R.string.show_details,
        R.string.first_air_date,
        R.string.first_air_date_unknown,
        R.string.untitled_show,
        R.color.lavender,
        true
    ),
    ARTIST(
        R.string.details_artist_eyebrow,
        R.string.artist_details,
        R.string.popularity,
        R.string.popularity_unknown,
        R.string.unknown_artist,
        R.color.teal,
        false
    )
}

data class DetailsContent(
    val type: DetailsType,
    val title: String,
    val imagePath: String?,
    val overview: String?,
    val metadataValue: String?
)

fun Movie.toDetailsContent() = DetailsContent(
    type = DetailsType.MOVIE,
    title = title.orEmpty(),
    imagePath = posterPath,
    overview = overview,
    metadataValue = releaseDate
)

fun TvShow.toDetailsContent() = DetailsContent(
    type = DetailsType.SHOW,
    title = name.orEmpty(),
    imagePath = posterPath,
    overview = overview,
    metadataValue = firstAirDate
)

fun Actor.toDetailsContent() = DetailsContent(
    type = DetailsType.ARTIST,
    title = name.orEmpty(),
    imagePath = profilePath,
    overview = null,
    metadataValue = popularity?.let { String.format(Locale.US, "%.1f", it) }
)
