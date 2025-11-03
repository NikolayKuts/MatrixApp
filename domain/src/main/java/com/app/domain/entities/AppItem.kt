package com.app.domain.entities

import java.time.Instant

data class AppItem(
    val id: String,
    val type: AppType,
    val name: String,
    val artistName: String,
    val releaseDate: Instant,
    val kind: String,
    val artworkUrl100: String,
    val genres: List<String>,
    val url: String,
    val isFavorite: Boolean,
)