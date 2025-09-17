package com.lilstiffy.mockgps

import android.app.Application
import com.lilstiffy.mockgps.service.VibratorService
import com.lilstiffy.mockgps.storage.StorageManager

class MockGpsClientApp : Application() {
    companion object {
        lateinit var shared: MockGpsClientApp
            private set
    }

    override fun onCreate() {
        super.onCreate()
        shared = this
        StorageManager.initialise(this)
        VibratorService.initialise(this)
    }

}