package com.itrjwyss.smart

import android.app.Application
import com.itrjwyss.smart.di.dataModule
import com.itrjwyss.smart.di.networkModule
import com.itrjwyss.smart.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class SmartApp : Application() {

    companion object {
        val APP_GENERAL_TAG = "SMART_APP"
    }
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@SmartApp)
            modules(
                dataModule,
                networkModule,
                presentationModule
            )
        }
    }
}
