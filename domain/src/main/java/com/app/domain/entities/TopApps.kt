package com.app.domain.entities

import java.time.Instant

data class TopApps(
    val title: String,
    val feedId: String,
    val author: Author,
    val links: List<Link>,
    val copyright: String,
    val country: String,
    val iconUrl: String,
    val updatedAt: Instant,
    val apps: List<AppItem>
)
