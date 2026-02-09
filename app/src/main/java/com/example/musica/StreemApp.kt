package com.example.musica

import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import com.example.musica.di.appModule
import android.app.Application

class StreamApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@StreamApp)
            modules(appModule)
        }
    }
}