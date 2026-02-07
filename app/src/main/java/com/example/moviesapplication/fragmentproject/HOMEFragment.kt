package com.example.moviesapplication.fragmentproject

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moviesapplication.Autintication.login
import com.example.moviesapplication.R
import com.example.moviesapplication.model.Movie
import com.example.moviesapplication.moviesAdapter.MovieAdapter
import com.example.moviesapplication.MoviesActivity // تأكد اسم الكلاس صحيح

class HOMEFragment : Fragment() {

    private lateinit var adapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_h_o_m_e, container, false)
        setHasOptionsMenu(true)
        // قائمة التصنيفات
        val data = ArrayList<Movie>()

        data.add(Movie("action", "Action", "Action movies are exciting films full of action, fights, and fast-paced scenes.", "Action"))
        data.add(Movie("drama", "Drama", "Drama movies explore emotional stories and character development.", "Drama"))
        data.add(Movie("imginary", "Imaginary", "Fantasy movies take viewers to magical worlds full of imagination and adventure.", "Imaginary"))
        data.add(Movie("herror", "Horror", "Horror movies are designed to scare viewers with suspense and fear.", "Horror"))
        data.add(Movie("romantic", "Romantic", "Romantic movies focus on love stories and emotions.", "Romantic"))
        data.add(Movie("histroic", "Historic", "Historical movies depict past events and important moments.", "Historic"))
        data.add(Movie("culture", "Cultural", "Cultural movies explore traditions, history, and values.", "Cultural"))
        data.add(Movie("cartoon", "Cartoon", "Cartoon movies are colorful and fun for all ages.", "Cartoon"))
        data.add(Movie("comady", "Comdy", "Comedy movies are fun and entertaining films that make people laugh.", "Komdy"))
        data.add(Movie("islamic", "Islamic", "Islamic movies focus on faith, values, and inspiring stories.", "Islamic"))

        val recyclerView = root.findViewById<RecyclerView>(R.id.rvMove)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = MovieAdapter(requireContext(), data) { movie ->
            // عند الضغط على أي تصنيف، نفتح شاشة الأفلام ونرسل اسم التصنيف
            Toast.makeText(requireContext(), "open ${movie.name} category", Toast.LENGTH_SHORT).show()

            val i = Intent(requireContext(), MoviesActivity::class.java)
            i.putExtra("category", movie.name) // نرسل اسم التصنيف
            startActivity(i)
        }

        recyclerView.adapter = adapter

        return root
    }
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.search, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            else -> super.onOptionsItemSelected(item)
        }
    }
}
