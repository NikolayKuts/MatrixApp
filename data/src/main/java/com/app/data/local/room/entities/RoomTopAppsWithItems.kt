package com.app.data.local.room.entities

import androidx.room.Embedded
import androidx.room.Relation

data class RoomTopAppsWithItems(
    @Embedded val topApps: RoomTopApps,

    @Relation(
        parentColumn = "feedId",
        entityColumn = "feedId"
    )
    val appItems: List<RoomAppItem>,
)