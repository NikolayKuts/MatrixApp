package com.app.data.local.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.app.data.local.room.entities.RoomAppItem
import com.app.data.local.room.entities.RoomTopApps
import com.app.data.local.room.entities.RoomTopAppsWithItems
import kotlinx.coroutines.flow.Flow

@Dao
interface TopAppsDao {

    @Upsert
    suspend fun upsertTopApps(topApps: RoomTopApps)

    @Transaction
    @Query("SELECT * FROM top_apps WHERE feedId = :feedId LIMIT 1")
    fun observeTopAppsWithItems(feedId: String): Flow<RoomTopAppsWithItems?>

    @Query("DELETE FROM app_items WHERE feedId = :feedId")
    suspend fun deleteAppItemsByFeedId(feedId: String)

    @Upsert
    suspend fun upsertAppItems(items: List<RoomAppItem>)

    @Query("UPDATE app_items SET isFavorite = :isFavorite WHERE id = :appId")
    suspend fun updateFavorite(appId: String, isFavorite: Boolean)
}