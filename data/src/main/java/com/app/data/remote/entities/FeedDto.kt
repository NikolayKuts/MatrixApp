package com.app.data.remote.entities

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FeedDto(
    val title: String,
    val id: String,
    val author: AuthorDto,
    val links: List<LinkDto>,
    val copyright: String,
    val country: String,
    @SerialName("icon") val iconUrl: String,
    @SerialName("updated") val updatedAt: String,
    @SerialName("results") val apps: List<AppItemDto>
)