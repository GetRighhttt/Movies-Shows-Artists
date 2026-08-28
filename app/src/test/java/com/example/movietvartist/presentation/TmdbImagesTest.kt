package com.example.movietvartist.presentation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TmdbImagesTest {

    @Test
    fun relativePathUsesCanonicalCachedImageSize() {
        assertEquals(
            "https://image.tmdb.org/t/p/w500/poster.jpg",
            tmdbImageUrl("/poster.jpg")
        )
    }

    @Test
    fun slashlessPathIsParsedCorrectly() {
        assertEquals(
            "https://image.tmdb.org/t/p/w500/poster.jpg",
            tmdbImageUrl("poster.jpg")
        )
    }

    @Test
    fun absoluteUrlIsNotModified() {
        val url = "https://example.com/profile.jpg"
        assertEquals(url, tmdbImageUrl(url))
    }

    @Test
    fun blankPathDoesNotCreateAnInvalidRequest() {
        assertNull(tmdbImageUrl("  "))
    }
}
