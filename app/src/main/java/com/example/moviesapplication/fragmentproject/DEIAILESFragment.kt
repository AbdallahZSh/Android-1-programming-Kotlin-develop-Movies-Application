package com.example.moviesapplication.fragmentproject

import android.annotation.SuppressLint
import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import coil.load
import com.example.moviesapplication.R
import com.example.moviesapplication.databinding.ActivityMainBinding

class DEIAILESFragment : Fragment() {
    private lateinit var binding: ActivityMainBinding  // تعريف ViewBinding

    @SuppressLint("UseRequireInsteadOfGet", "MissingInflatedId", "CutPasteId")
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val root = inflater.inflate(R.layout.fragment_d_e_i_a_i_l_e_s, container, false)

        //identy to element with xml
        val btnWatch= root.findViewById<Button>(R.id.btnWatch)
        val ratingBar = root!!.findViewById<RatingBar>(R.id.ratingBar)
        val imageDetails = root.findViewById<ImageView>(R.id.imageDetails)
        val nameDetails = root.findViewById<TextView>(R.id.nameDetails)
        val detailsDetails = root.findViewById<TextView>(R.id.detailsDetails)

        //respones data
        val resName = arguments?.getString("movieName")
        val resDetails = arguments?.getString("movieDetails")
        val resImage = arguments?.getString("movieImage")
        val resRating = arguments?.getFloat("movieRating")

        //template data to element
        imageDetails.load(resImage) {

            placeholder(R.drawable.image1)
            error(R.drawable.spiderma)
        }
        if (imageDetails==null){
            Log.e("imageDetails", "imageDetails is null")
            Toast.makeText(requireContext(), "Image Not Found", Toast.LENGTH_SHORT).show()
        }
        nameDetails.text = resName
        detailsDetails.text = resDetails
        ratingBar.rating = resRating ?: 0f

        //this is code save rating
        val sharedPreferences = requireActivity().getSharedPreferences("MovieData", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
            editor.putFloat("ratingBar", rating).apply()   //storge
        }
        ratingBar.rating = sharedPreferences.getFloat("ratingBar", 0f)  //display


        btnWatch.setOnClickListener {
                val movieUrl = "https://www.facebook.com/reel/585411471278825?sfnsn=wa&mibextid=6AJuK9"
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(movieUrl))
                startActivity(intent)
        }
        return root
    }

}