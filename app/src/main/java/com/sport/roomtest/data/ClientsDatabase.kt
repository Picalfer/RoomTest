package com.sport.roomtest.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sport.roomtest.data.model.User

@Database(version = 1, exportSchema = false, entities = [User::class])
abstract class ClientsDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var Instance: ClientsDatabase? = null

        fun getDatabase(context: Context): ClientsDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, ClientsDatabase::class.java, "user_database")
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}