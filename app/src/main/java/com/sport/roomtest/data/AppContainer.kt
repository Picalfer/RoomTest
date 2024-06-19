package com.sport.roomtest.data

import android.content.Context

interface AppContainer {
    val usersRepository: UserRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val usersRepository: UserRepository by lazy {
        OfflineUserRepository(ClientsDatabase.getDatabase(context).userDao())
    }

}