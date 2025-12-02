package com.example.up2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.squareup.picasso.Picasso
import org.json.JSONObject
import android.content.Intent
import java.net.HttpURLConnection
import java.net.URL

class MoviesScreen : AppCompatActivity() {
    private lateinit var moviesContainer: LinearLayout
    private val apiKey = "ceb197dd"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies_screen)

        moviesContainer = findViewById(R.id.moviesContainer)

        loadMovies()
    }

    private fun loadMovies() {
        Thread {
            try {
                val url = URL("https://www.omdbapi.com/?s=movie&apikey=$apiKey")
                val connection = url.openConnection() as HttpURLConnection
                connection.requestMethod = "GET"

                val inputStream = connection.inputStream
                val response = inputStream.bufferedReader().use { it.readText() }
                connection.disconnect()

                val jsonObject = JSONObject(response)
                val moviesArray = jsonObject.getJSONArray("Search")

                val movies = mutableListOf<Movie>()
                for (i in 0 until moviesArray.length()) {
                    val movieJson = moviesArray.getJSONObject(i)
                    val title = movieJson.getString("Title")
                    val poster = movieJson.getString("Poster")
                    movies.add(Movie(title, poster))
                }

                // Показываем фильмы в основном потоке
                runOnUiThread {
                    showMovies(movies)
                }

            } catch (e: Exception) {
                e.printStackTrace()
                runOnUiThread {
                    showError("Не удалось загрузить фильмы")
                }
            }
        }.start()
    }

    private fun showMovies(movies: List<Movie>) {
        val inflater = LayoutInflater.from(this)

        for (movie in movies) {
            val movieView = inflater.inflate(R.layout.item_movie, moviesContainer, false)

            val imageView = movieView.findViewById<ImageView>(R.id.movieImageView)
            val titleView = movieView.findViewById<TextView>(R.id.movieTitleTextView)


            titleView.text = movie.Title

            Picasso.get()
                .load(movie.Poster)
                .placeholder(R.drawable.placeholder)
                .into(imageView)
            moviesContainer.addView(movieView)
        }
    }

    private fun showError(message: String) {
        val errorText = TextView(this).apply {
            text = message
        }
        moviesContainer.addView(errorText)
    }
    fun Back(view: View){
        val intent = Intent(this, MainScreen::class.java)
        startActivity(intent)
    }
}