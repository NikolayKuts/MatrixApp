package com.app.data.local.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.app.data.local.room.dao.AppItemDao
import com.app.data.local.room.dao.TopAppsDao
import com.app.data.local.room.entities.RoomAppItem
import com.app.data.local.room.entities.RoomTopApps

@Database(
    entities = [RoomAppItem::class, RoomTopApps::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(RoomConverters::class)
abstract class RoomAppsStoreDatabase : RoomDatabase() {

    companion object Companion {

        private const val NAME = "appstore.db"
        @Volatile private var INSTANCE: RoomAppsStoreDatabase? = null

        fun getInstance(context: Context): RoomAppsStoreDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    RoomAppsStoreDatabase::class.java,
                    NAME
                ).build().also { INSTANCE = it }
            }
    }


    abstract fun appItemDao(): AppItemDao
    abstract fun topAppsDao(): TopAppsDao
}