package com.app.data.local.room

import androidx.room.TypeConverter
import kotlinx.serialization.json.Json
import java.time.Instant

object RoomConverters {

    private val json = Json { encodeDefaults = true }

    @TypeConverter
    @JvmStatic fun toInstant(value: Long?): Instant? = value?.let(Instant::ofEpochMilli)

    @TypeConverter
    @JvmStatic fun fromInstant(value: Instant?): Long? = value?.toEpochMilli()

    @TypeConverter
    @JvmStatic fun toStringList(jsonValue: String?): List<String> {
        return if (jsonValue.isNullOrEmpty()) {
            emptyList()
        } else {
            runCatching { json.decodeFromString<List<String>>(jsonValue) }
                .getOrDefault(emptyList())
        }
    }

    @TypeConverter
    @JvmStatic
    fun fromStringList(list: List<String>?): String {
        return json.encodeToString(list ?: emptyList())
    }
}