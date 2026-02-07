package com.example.moviesapplication

import android.content.Intent
import android.os.Bundle
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moviesapplication.db.DataBase
import com.example.moviesapplication.fragmentproject.DEIAILESFragment
import com.example.moviesapplication.model.Movie
import com.example.moviesapplication.moviesAdapter.MovieAdapter

class MoviesActivity : AppCompatActivity() {

    private lateinit var adapter: MovieAdapter
    private val movieList = ArrayList<Movie>()
    private lateinit var db: DataBase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies) // تأكد عندك layout فيه RecyclerView

        val recyclerView = findViewById<RecyclerView>(R.id.rvMovies)
        recyclerView.layoutManager = LinearLayoutManager(this)
        //-----------------------------------------------------
        db = DataBase(this)

        // اسم التصنيف اللي وصلنا من HOMEFragment
        val category = intent.getStringExtra("category") ?: ""

        // جلبنا كل الأفلام من قاعدة البيانات حسب التصنيف، وحطيناها في القائمة اللي رح نعرضها في RecyclerView.
        movieList.addAll(db.getMoviesByCategory(category))
        //movieList هذه الاضافة اي اطلعلي كل البيانات هذول حطهم ب لست علشان اعرضهم
        //--------------------------------------------------------
        adapter = MovieAdapter(this, movieList) { movie ->
            Toast.makeText(this, "Click ${movie.name}", Toast.LENGTH_SHORT).show()
            val DEIAILESFragment = DEIAILESFragment()

            val bundle = Bundle().apply {
                putString("movieName", movie.name)
                putString("movieDetails", movie.details)
                putString("movieImage", movie.image)
            }

            DEIAILESFragment.arguments = bundle
            supportFragmentManager.beginTransaction()
                .replace(R.id.movieContainer, DEIAILESFragment)
                .addToBackStack(null) // علشان زر الرجوع
                .commit()

        }
        recyclerView.adapter = adapter
    }
}
