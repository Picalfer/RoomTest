package com.sport.roomtest.data

import android.content.Context

interface AppContainer {
    val userRepository: UserRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val userRepository: UserRepository by lazy {
        OfflineUserRepository(ClientsDatabase.getDatabase(context).userDao())
    }

}