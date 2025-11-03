package com.app.data.local.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.app.data.local.room.entities.RoomTopApps
import kotlinx.coroutines.flow.Flow

@Dao
interface TopAppsDao {
    @Upsert
    suspend fun upsert(feed: RoomTopApps)

    @Query("SELECT * FROM top_apps WHERE feedId = :feedId LIMIT 1")
    fun observe(feedId: String): Flow<RoomTopApps?>

    @Query("DELETE FROM top_apps")
    suspend fun clearAll()
}