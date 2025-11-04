package com.app.domain.entities

data class TopApps(
    val title: String,
    val feedId: String,
    val apps: List<AppItem>
)
