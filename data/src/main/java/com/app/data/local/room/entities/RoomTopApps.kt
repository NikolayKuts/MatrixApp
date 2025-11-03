package com.app.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.Instant

@Entity(tableName = "top_apps")
data class RoomTopApps(
    val title: String,
    @PrimaryKey val feedId: String,
    val authorName: String,
    val authorUrl: String,
    val linksJson: String,
    val copyright: String,
    val country: String,
    val iconUrl: String,
    val updatedAt: Instant,
    val appsJson: String,
)