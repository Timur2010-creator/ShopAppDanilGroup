package com.timur2010creator.shopapp

import android.app.Application
import com.timur2010creator.shopapp.data.di.dataModule
import com.timur2010creator.shopapp.domain.di.domainModule
import com.timur2010creator.shopapp.ui.di.uiModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.logger.Level

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@App)
            modules(
                dataModule,
                domainModule,
                uiModule
            )
        }
    }
}