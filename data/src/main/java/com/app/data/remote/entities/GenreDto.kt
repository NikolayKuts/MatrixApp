package com.app.data.remote.entities

import kotlinx.serialization.Serializable

@Serializable
data class GenreDto(
    val genreId: String? = null,
    val name: String? = null,
    val url: String? = null
)