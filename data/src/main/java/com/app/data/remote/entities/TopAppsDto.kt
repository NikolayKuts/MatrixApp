package com.app.data.remote.entities

import kotlinx.serialization.Serializable

@Serializable
data class TopAppsDto(
    val feed: FeedDto
)