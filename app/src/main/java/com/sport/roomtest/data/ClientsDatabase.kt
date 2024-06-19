package com.sport.roomtest.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.google.gson.Gson
import com.sport.roomtest.data.model.User


@Database(version = 2, exportSchema = false, entities = [User::class])
@TypeConverters(Converters::class)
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


class Converters {

    @TypeConverter
    fun jsonToList(value: String) = Gson().fromJson(value, Array<String>::class.java).toList()

    @TypeConverter
    fun listToJson(value: List<String>) = Gson().toJson(value)
}
