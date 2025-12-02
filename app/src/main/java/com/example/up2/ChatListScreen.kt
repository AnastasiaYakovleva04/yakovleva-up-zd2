package com.example.up2

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ArrayAdapter
import android.widget.TextView

class ChatListScreen : AppCompatActivity() {
    lateinit var chatsList : ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat_list_screen)

        chatsList = findViewById(R.id.chats_list)

        val db = ChatListDb.getDb(this)
        if (db.chatDao().getAll().isEmpty()){
            db.chatDao().insertAll(
                ChatListDbEntity(title = "Lucifer"),
                ChatListDbEntity(title = "The Witcher"),
                ChatListDbEntity(title = "Lost"),
                ChatListDbEntity(title = "The Magicians"),
            )
        }
        val chats = db.chatDao().getAll()
        val titles = chats.map {it.title}
        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_list_item_1,
            titles
        ) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                (view as TextView).setTextColor(Color.WHITE)
                return view
            }
        }

        chatsList.adapter = adapter
    }
    fun Back(view: View){
        val intent = Intent(this, MainScreen::class.java)
        startActivity(intent)
    }
}