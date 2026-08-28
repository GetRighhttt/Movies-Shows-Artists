package com.example.movietvartist.presentation.details

import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.data.model.tvshow.TvShow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DetailsContentTest {

    @Test
    fun movieMapsToReusableDetailsContent() {
        val movie = Movie(
            id = 1,
            overview = "Overview",
            posterPath = "/movie.jpg",
            releaseDate = "2026-08-28",
            title = "Movie"
        )

        assertEquals(
            DetailsContent(
                type = DetailsType.MOVIE,
                title = "Movie",
                imagePath = "/movie.jpg",
                overview = "Overview",
                metadataValue = "2026-08-28"
            ),
            movie.toDetailsContent()
        )
    }

    @Test
    fun showMapsToReusableDetailsContent() {
        val show = TvShow(
            firstAirDate = "2026-08-28",
            id = 2,
            name = "Show",
            overview = "Overview",
            posterPath = "/show.jpg"
        )

        assertEquals(DetailsType.SHOW, show.toDetailsContent().type)
        assertEquals("2026-08-28", show.toDetailsContent().metadataValue)
    }

    @Test
    fun artistMapsPopularityAndOmitsOverview() {
        val artist = Actor(
            id = 3,
            name = "Artist",
            popularity = 73.54,
            profilePath = "/artist.jpg"
        )

        val content = artist.toDetailsContent()

        assertEquals(DetailsType.ARTIST, content.type)
        assertEquals("73.5", content.metadataValue)
        assertNull(content.overview)
    }
}
