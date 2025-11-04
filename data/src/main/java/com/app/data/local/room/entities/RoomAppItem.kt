package com.app.data.local.room.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.app.domain.entities.AppType

@Entity(
    tableName = "app_items",
    foreignKeys = [
        ForeignKey(
            entity = RoomTopApps::class,
            parentColumns = ["feedId"],
            childColumns = ["feedId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("feedId")]
)
data class RoomAppItem(
    @PrimaryKey val id: String,
    val feedId: String,
    val type: AppType,
    val name: String,
    val artworkUrl100: String,
    val isFavorite: Boolean,
)