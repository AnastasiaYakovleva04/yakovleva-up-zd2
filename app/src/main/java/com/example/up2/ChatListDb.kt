package com.example.up2

import android.content.Context
import androidx.room.RoomDatabase
import androidx.room.Database
import androidx.room.Room


@Database(
    version = 1,
    entities = [ChatListDbEntity::class]
)
abstract class ChatListDb: RoomDatabase() {
    abstract fun chatDao(): Dao

    companion object{
        fun getDb(context: Context) : ChatListDb{
            return Room.databaseBuilder(context, ChatListDb::class.java, "chat_db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}