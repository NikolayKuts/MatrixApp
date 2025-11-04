package com.app.di

import com.app.data.di.dataModule
import com.app.presentation.di.presentationModule

val allDiModule = listOf(
    presentationModule,
    dataModule
)