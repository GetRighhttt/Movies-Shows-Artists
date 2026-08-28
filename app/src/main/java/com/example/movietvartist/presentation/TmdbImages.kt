package com.example.movietvartist.presentation

private const val TMDB_IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500/"

fun tmdbImageUrl(path: String?): String? {
    val normalizedPath = path?.trim()?.takeIf(String::isNotEmpty) ?: return null
    if (normalizedPath.startsWith("https://") || normalizedPath.startsWith("http://")) {
        return normalizedPath
    }
    return TMDB_IMAGE_BASE_URL + normalizedPath.removePrefix("/")
}
