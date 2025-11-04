package com.app.presentation.common

import com.app.domain.entities.AppItem
import com.app.domain.entities.AppType

data class AppItemUi(
    val id: String,
    val name: String,
    val artworkUrl100: String,
    val isFavorite: Boolean,
    val type: AppType
) {

    companion object {

        fun AppItem.toUi(type: AppType): AppItemUi = AppItemUi(
            id = id,
            name = name,
            artworkUrl100 = artworkUrl100,
            isFavorite = isFavorite,
            type = type
        )
    }
}