package com.app.data.local.room.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "top_apps")
data class RoomTopApps(
    val title: String,
    @PrimaryKey val feedId: String,
)