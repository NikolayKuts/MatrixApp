package com.app.data.remote

import com.app.data.remote.retrofit.AppStoreApi

interface IAppsService {

    fun getClient(): AppStoreApi
}