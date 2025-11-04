package com.app.data.local.room

import com.app.data.local.room.entities.RoomAppItem
import com.app.data.local.room.entities.RoomTopAppsWithItems
import com.app.domain.entities.AppItem
import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps

fun RoomTopAppsWithItems.toDomainEntity(appType: AppType): TopApps {
    return TopApps(
        title = topApps.title,
        feedId = topApps.feedId,
        apps = appItems.map { roomItem ->
            AppItem(
                id = roomItem.id,
                type = appType,
                name = roomItem.name,
                isFavorite = roomItem.isFavorite,
                artworkUrl100 = roomItem.artworkUrl100,
            )
        }
    )
}

fun AppItem.toRoomEntity(feedId: String): RoomAppItem = RoomAppItem(
    id = id,
    feedId = feedId,
    type = type,
    name = name,
    artworkUrl100 = artworkUrl100,
    isFavorite = isFavorite,
)

