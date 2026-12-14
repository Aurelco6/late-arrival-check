package com.example.hotel.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("late-arrival-check", "engine ready=$ok ($message)") }
    }
}
