package com.app.domain.entities

data class AppItem(
    val id: String,
    val type: AppType,
    val name: String,
    val artworkUrl100: String,
    val isFavorite: Boolean,
)