package com.app.data.remote.retrofit

import com.app.data.remote.IAppsService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import kotlin.time.Duration.Companion.seconds

object RetrofitAppsService : IAppsService {

    const val BASE_URL = "https://rss.applemarketingtools.com/"
    const val CONTENT_TYPE = "application/json"

    private val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
    }

    override fun getClient(): AppStoreApi = getRetrofit()
        .create<AppStoreApi>()

    private fun getRetrofit(): Retrofit {
        val contentType = CONTENT_TYPE.toMediaType()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttp())
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

    private fun okHttp(): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(10.seconds)
        .readTimeout(15.seconds)
        .writeTimeout(15.seconds)
        .addInterceptor(getLoggingInterceptor())
        .build()

    private fun getLoggingInterceptor(): HttpLoggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }
}