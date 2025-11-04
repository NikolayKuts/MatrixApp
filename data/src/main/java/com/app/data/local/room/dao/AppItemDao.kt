package com.app.data.local.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.app.data.local.room.entities.RoomAppItem
import com.app.domain.entities.AppType
import kotlinx.coroutines.flow.Flow

@Dao
interface AppItemDao {
    @Upsert
    suspend fun upsertAll(items: List<RoomAppItem>)

    @Query("SELECT * FROM app_items WHERE type = :type ORDER BY name")
    fun observeByType(type: AppType): Flow<List<RoomAppItem>>

    @Query("SELECT id FROM app_items WHERE isFavorite = 1 AND type = :type")
    suspend fun getFavoriteIds(type: AppType): List<String>

    @Query("DELETE FROM app_items")
    suspend fun clearAll()
}