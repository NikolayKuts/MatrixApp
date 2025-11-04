package com.app.data.remote

import com.app.data.remote.entities.AppItemDto
import com.app.data.remote.entities.TopAppsDto
import com.app.domain.entities.AppItem
import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps

fun TopAppsDto.toDomainEntities(type: AppType): TopApps = TopApps(
    title = feed.title,
    feedId = feed.id,
    apps = feed.apps.map { it.toDomainEntities(type) },
)

fun AppItemDto.toDomainEntities(type: AppType): AppItem {
    return AppItem(
        id = id,
        type = type,
        name = name,
        artworkUrl100 = artworkUrl100,
        isFavorite = false
    )
}