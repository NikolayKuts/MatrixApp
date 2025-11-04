package com.app.data.local.room

import androidx.room.withTransaction
import com.app.data.local.room.dao.AppItemDao
import com.app.data.local.room.dao.TopAppsDao
import com.app.data.local.room.entities.RoomAppItem
import com.app.data.local.room.entities.RoomTopApps
import com.app.domain.dataSources.ILocalAppsDataSource
import com.app.domain.entities.AppType
import com.app.domain.entities.TopApps
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map

class RoomLocalAppsDataSource(
    private val dataBase: RoomAppsStoreDatabase
) : ILocalAppsDataSource {

    companion object {

        private const val FREE_FEED_ID: String = "top-free"
        private const val PAID_FEED_ID: String = "top-paid"
    }

    private val topAppsDao: TopAppsDao = dataBase.topAppsDao()
    private val appItemsDao: AppItemDao = dataBase.appItemDao()

    override fun fetchFreeApps(): Flow<TopApps> {
        return topAppsDao
            .observeTopAppsWithItems(FREE_FEED_ID)
            .filterNotNull()
            .map { roomTopAppsWithItems ->
                roomTopAppsWithItems.toDomainEntity(AppType.Free)
            }
    }

    override fun fetchPaidApps(): Flow<TopApps> {
        return topAppsDao
            .observeTopAppsWithItems(PAID_FEED_ID)
            .filterNotNull()
            .map { roomTopAppsWithItems ->
                roomTopAppsWithItems.toDomainEntity(AppType.Paid)
            }
    }

    override suspend fun replaceFreeApps(value: TopApps) {
        val topAppsEntity = RoomTopApps(
            feedId = FREE_FEED_ID,
            title = value.title,
        )

        val appItemsEntities: List<RoomAppItem> = value.apps.map { appItem ->
            appItem.toRoomEntity(feedId = FREE_FEED_ID)
        }

        dataBase.withTransaction {
            topAppsDao.upsertTopApps(topAppsEntity)
            topAppsDao.deleteAppItemsByFeedId(FREE_FEED_ID)
            topAppsDao.upsertAppItems(appItemsEntities)
        }
    }

    override suspend fun replacePaidApps(value: TopApps) {
        val topAppsEntity = RoomTopApps(
            feedId = PAID_FEED_ID,
            title = value.title,
        )

        val appItemsEntities: List<RoomAppItem> = value.apps.map { appItem ->
            appItem.toRoomEntity(feedId = PAID_FEED_ID)
        }

        dataBase.withTransaction {
            topAppsDao.upsertTopApps(topAppsEntity)
            topAppsDao.deleteAppItemsByFeedId(PAID_FEED_ID)
            topAppsDao.upsertAppItems(appItemsEntities)
        }
    }


    override suspend fun updateFavorite(appId: String, isFavorite: Boolean) {
        topAppsDao.updateFavorite(appId = appId, isFavorite = isFavorite)
    }

    override suspend fun getFavoriteIds(type: AppType): Set<String> {
        return appItemsDao.getFavoriteIds(type).toSet()
    }
}