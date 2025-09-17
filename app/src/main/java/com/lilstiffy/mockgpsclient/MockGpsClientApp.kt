package com.lilstiffy.mockgpsclient

import android.app.Application
import com.lilstiffy.mockgpsclient.service.VibratorService
import com.lilstiffy.mockgpsclient.storage.StorageManager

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