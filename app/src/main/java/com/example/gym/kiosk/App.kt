package com.example.gym.kiosk

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("gym-checkin-kiosk", "engine ready=$ok ($message)") }
    }
}
