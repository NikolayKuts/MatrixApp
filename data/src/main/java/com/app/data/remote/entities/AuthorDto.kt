package com.app.data.remote.entities

import kotlinx.serialization.Serializable

@Serializable
data class AuthorDto(
    val name: String,
    val url: String
)