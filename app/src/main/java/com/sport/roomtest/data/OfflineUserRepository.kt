package com.sport.roomtest.data

import com.sport.roomtest.data.model.User
import kotlinx.coroutines.flow.Flow

class OfflineUserRepository(private val userDao: UserDao) : UserRepository {
    override suspend fun insertUser(user: User) {
        userDao.insert(user)
    }

    override suspend fun deleteUser(user: User) {
        userDao.delete(user)
    }

    override suspend fun updateUser(user: User) {
        userDao.update(user)
    }

    override fun getAllUsersStream(): Flow<List<User>> {
        return userDao.getAllUsers()
    }

    override fun getUserStream(id: Int): Flow<User> {
        return userDao.getUser(id)
    }

    override fun deleteAll() {
        userDao.deleteAll()
    }
}