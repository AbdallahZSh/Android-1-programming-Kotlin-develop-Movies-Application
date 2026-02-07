package com.example.moviesapplication.fragmentproject

import android.R.attr.data
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.provider.MediaStore.Images.Media.getBitmap
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.moviesapplication.List.ActionFragment
import com.example.moviesapplication.MoviesActivity
import com.example.moviesapplication.R
import com.example.moviesapplication.db.DataBase
import kotlin.jvm.java

@Suppress("DEPRECATION")
class ADDFILMFragment : Fragment() {
init {

}
    @SuppressLint("MissingInflatedId", "UseRequireInsteadOfGet", "SuspiciousIndentation")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_a_d_d_f_i_l_m, container, false)
        Toast.makeText(activity, "Add Fragment", Toast.LENGTH_SHORT).show()

        val ratingbar = root.findViewById<RatingBar>(R.id.ratingBar)
        val spinnerFilm = root.findViewById<Spinner>(R.id.spinnerFilm)
        val txtName = root.findViewById<EditText>(R.id.etName)
        val txtDetails = root.findViewById<EditText>(R.id.etDetails)
        val txtYear = root.findViewById<EditText>(R.id.etYear)
        val txtImage = root.findViewById<EditText>(R.id.txtImage)

        val btnAdd = root.findViewById<Button>(R.id.btnAdd)
        val btnView = root.findViewById<Button>(R.id.btnView)
        val category = spinnerFilm.selectedItem.toString()

         val imageName = txtImage.text.toString()//image name enter user

        /*btnAdd => this user input forms information there for i take to data and storge to data base
        * and added AlertDialog Check operation. How to Added Successfully?*/
        btnAdd.setOnClickListener {

            if (txtName.text.isEmpty() || txtDetails.text.isEmpty()) {
                Toast.makeText(requireContext(), "Fill Fields", Toast.LENGTH_SHORT).show()
            } else {
                val db = DataBase(requireContext())
                val b = db.insertMovie(
                    txtName.text.toString(),
                    txtDetails.text.toString(),
                    spinnerFilm.selectedItem.toString(),
                    imageName

                )
                if (b) {
                        Toast.makeText(requireContext(), "Added Successfully", Toast.LENGTH_SHORT).show()
                        txtName.text.clear()
                        txtDetails.text.clear()
                        txtYear.text.clear()
                        txtImage.text.clear()
                        spinnerFilm.setSelection(0)

                } else {
                    Toast.makeText(requireContext(), "Failed Add", Toast.LENGTH_SHORT).show()
                }
            }
        }
        btnView.setOnClickListener {
            //عند الضغط على الزر ببعثني الى واجهة فراجمنت لعرض الفيلم المضاف فقط واسمها ActionFragment
            parentFragmentManager.beginTransaction().replace(R.id.mainContainer, ActionFragment()).addToBackStack(null).commit()
        }
        return root
    }
}
//if (b) {
//                    val builder = AlertDialog.Builder(requireContext())
//                    builder.setTitle("Add Movie")
//                    builder.setMessage("Are you want to Added Movie?")
//                    builder.setPositiveButton("yes") { d, i ->
//    Toast.makeText(requireContext(), "Added Successfully", Toast.LENGTH_SHORT).show()
//                        builder.create().show()
//    txtName.text.clear()
//    txtDetails.text.clear()
//    txtYear.text.clear()
//    txtImage.text.clear()
//    spinnerFilm.setSelection(0)
//                    }
//                    builder.setNegativeButton("No") { d, i ->
//                        d.dismiss()
//                    }
//
//} else {
//    Toast.makeText(requireContext(), "Failed Add", Toast.LENGTH_SHORT).show()
//}