package com.raji.got

import android.app.Application
import com.raji.got.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.loadKoinModules
import org.koin.core.context.startKoin

class GotApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@GotApplication)
            loadKoinModules(appModule)
        }
    }
}