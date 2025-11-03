package com.app.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.app.domain.entities.AppType
import java.time.Instant

@Entity(tableName = "app_items")
data class RoomAppItem(
    @PrimaryKey val id: String,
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