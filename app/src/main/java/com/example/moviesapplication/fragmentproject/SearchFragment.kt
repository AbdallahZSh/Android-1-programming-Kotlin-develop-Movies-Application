package com.example.moviesapplication.fragmentproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moviesapplication.R
import com.example.moviesapplication.db.DataBase
import com.example.moviesapplication.moviesAdapter.MovieAdapter

class SearchFragment : Fragment() {

    private lateinit var db: DataBase
    private lateinit var adapter: MovieAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_search, container, false)
        val txtSearch = root.findViewById<EditText>(R.id.edSearch)
        val ivSearch = root.findViewById<ImageView>(R.id.ivSearch)
        val rvSearchResults = root.findViewById<RecyclerView>(R.id.rvSearchResults)

        db = DataBase(requireContext())

        adapter = MovieAdapter(requireContext(), ArrayList()) { movie ->
            Toast.makeText(requireContext(), movie.name, Toast.LENGTH_SHORT).show()
            val DEIAILESFragment = DEIAILESFragment()
            val bundle = Bundle().apply {
                putString("movieName", movie.name)
                putString("movieDetails", movie.details)
                putString("movieImage", movie.image)
            }
            DEIAILESFragment.arguments = bundle
            parentFragmentManager.beginTransaction()
                .replace(R.id.searchContiner, DEIAILESFragment)
                .addToBackStack(null)
                .commit()

        }
        rvSearchResults.layoutManager = LinearLayoutManager(requireContext())
        rvSearchResults.adapter = adapter

        ivSearch.setOnClickListener {
            val searchText = txtSearch.text.toString().trim()
            if (searchText.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill the field", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = db.searchMovie(searchText)
            if (result.isEmpty()) {
                Toast.makeText(requireContext(), "No movies found", Toast.LENGTH_SHORT).show()
                adapter.setList(ArrayList()) // delete old
            } else {
                //display information film
                adapter.setList(result)
            }
        }

        return root
    }
}
