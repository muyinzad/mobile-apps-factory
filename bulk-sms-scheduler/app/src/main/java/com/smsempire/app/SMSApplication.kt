package com.smsempire.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SMSApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
