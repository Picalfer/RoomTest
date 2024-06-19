package com.sport.roomtest

import android.app.Application
import com.sport.roomtest.data.AppContainer
import com.sport.roomtest.data.AppDataContainer

class ClientsApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }

    companion object {
        lateinit var container: AppContainer
    }
}