package com.app.dailydiamondguide

import android.app.Application
import com.izooto.iZooto

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Initialize iZooto SDK
        iZooto.initialize(this).build()
    }
}
