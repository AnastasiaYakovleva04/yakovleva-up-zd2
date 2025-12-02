package com.example.up2

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chat_list")
data class ChatListDbEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String
)
