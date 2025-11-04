package com.app.data.remote.entities

import kotlinx.serialization.Serializable

@Serializable
data class AppItemDto(
    val id: String,
    val name: String,
    val artistName: String,
    val releaseDate: String,
    val kind: String,
    val artworkUrl100: String,
    val genres: List<GenreDto> = emptyList(),
    val url: String
)