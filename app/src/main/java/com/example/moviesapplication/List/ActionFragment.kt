package com.example.moviesapplication.List

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.moviesapplication.R
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.moviesapplication.db.DataBase
import com.example.moviesapplication.fragmentproject.DEIAILESFragment
import com.example.moviesapplication.model.Movie
import com.example.moviesapplication.moviesAdapter.MovieAdapter

class ActionFragment : Fragment() {


    @SuppressLint("CutPasteId")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_action, container, false)
        val lvfilmAction = root.findViewById<RecyclerView>(R.id.lvFilmAction)


        /*display data in RecyclerView
        *one you should Resource data
        *two you should to work knowledge or How display information and Is display data (LinearLayoutManager,GridLayoutManager)
        * three you should Adapter */


        val db = DataBase(requireContext())
        val data = db.getViewMovie()

        lvfilmAction.layoutManager = LinearLayoutManager(requireContext())

        val moviesAdapter = MovieAdapter(requireContext(), data) { movie ->
            // التنقل إلى Fragment جديد مع تمرير بيانات الفيلم
            val fragmentDetails = DEIAILESFragment()

            // تمرير اسم الفيلم
            val bundle = Bundle()
            bundle.putString("movieImage", movie.image)
            bundle.putString("movieName", movie.name)
            bundle.putString("movieDetails", movie.details)

            fragmentDetails.arguments = bundle

            //activity -> Activity = by Intent
            //activity -> Fragment = by supportFragmentManager
            //Fragment -> Fragment = by parentFragmentManager
            parentFragmentManager.beginTransaction()
                .replace(R.id.mainContainer, fragmentDetails)
                .addToBackStack(null) // للسماح بالرجوع
                .commit()
        }
        lvfilmAction.adapter = moviesAdapter

        return root
    }

}

//this is code list view
//        lvfilmaction.setOnItemClickListener { adapterview, view, i, l ->
//         parentFragmentManager.beginTransaction()
//          .replace(R.id.mainContainer, DEIAILESFragment())
//          .addToBackStack(null)
//          .commit()
//        }
