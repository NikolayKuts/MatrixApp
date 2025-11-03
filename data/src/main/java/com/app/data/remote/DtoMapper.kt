package com.app.data.remote

import com.app.data.remote.entities.AppItemDto
import com.app.data.remote.entities.AuthorDto
import com.app.data.remote.entities.TopAppsDto
import com.app.domain.entities.AppItem
import com.app.domain.entities.AppType
import com.app.domain.entities.Author
import com.app.domain.entities.Link
import com.app.domain.entities.TopApps
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

fun TopAppsDto.toDomainEntities(type: AppType): TopApps = TopApps(
    title = feed.title,
    feedId = feed.id,
    author = feed.author.toDomainEntity(),
    links = feed.links.map { Link(self = it.self) },
    copyright = feed.copyright,
    country = feed.country,
    iconUrl = feed.iconUrl,
    updatedAt = feed.updatedAt.toInstantFlexible(),
    apps = feed.apps.map { it.toDomainEntities(type) },
)

fun AppItemDto.toDomainEntities(type: AppType): AppItem {
    return AppItem(
        id = id,
        type = type,
        name = name,
        artistName = artistName,
        releaseDate = releaseDate.toInstantFlexible(),
        kind = kind,
        artworkUrl100 = artworkUrl100,
        genres = genres.mapNotNull { it.name },
        url = url,
        isFavorite = false
    )
}

fun AuthorDto.toDomainEntity(): Author = Author(name = name, url = url)

fun String.toInstantFlexible(): Instant {
    runCatching { return Instant.parse(this) }

    runCatching {
        return ZonedDateTime.parse(this, DateTimeFormatter.RFC_1123_DATE_TIME)
            .toInstant()
    }

    runCatching {
        val localDate = LocalDate.parse(this)

        return localDate.atStartOfDay(ZoneOffset.UTC).toInstant()
    }

    throw IllegalArgumentException("Unsupported date format: '$this'")
}