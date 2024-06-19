package com.sport.roomtest.data

import com.sport.roomtest.data.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(user: User)

    suspend fun deleteUser(user: User)

    suspend fun updateUser(user: User)

    fun getAllUsersStream(): Flow<List<User>>

    fun getUserStream(id: Int): Flow<User>

    fun deleteAll()
}