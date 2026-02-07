package com.example.moviesapplication.fragmentproject

import android.R.attr.data
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.text.Editable
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat.checkSelfPermission
import com.example.moviesapplication.R
import java.nio.file.Files.find

class EditProfileFragment : Fragment() {

    @SuppressLint("MissingInflatedId", "ObsoleteSdkInt", "UseKtx")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val root = inflater.inflate(R.layout.fragment_edit_profile, container, false)
        val imgEditProfile = root.findViewById<ImageView>(R.id.imgEditProfile)
        val btnSaveProfile = root.findViewById<Button>(R.id.btnSaveProfile)
        val edtFirstName = root.findViewById<EditText>(R.id.edtFirstName)
        val edtLastName = root.findViewById<EditText>(R.id.edtLastName)
        val edtEmail = root.findViewById<EditText>(R.id.edtEmail)
        val edtPassword = root.findViewById<EditText>(R.id.edtPassword)

        imgEditProfile.setOnClickListener {
        /* the all condition i use to knowledg to how this condition less Android 13  */
            //if(Build.VERSION.SDK_INT>=23){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (checkSelfPermission(requireContext(), android.Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(arrayOf(android.Manifest.permission.CAMERA), 200)
                    return@setOnClickListener
                } else {
                    val camera = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    startActivityForResult(camera, 200)

                }
            } else {
                val camera = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                startActivityForResult(camera, 200)
            }
        } // imgEditProfile.setOnCli

        btnSaveProfile.setOnClickListener {
            /* the line check condition.How all forms full or empty
            * is empty => give to Toast message
            * is not empty => executed code and replace fragment to Profile   */
            if (edtFirstName.text.isEmpty() || edtLastName.text.isEmpty() || edtEmail.text.isEmpty() || edtPassword.text.isEmpty()) {
                Toast.makeText(requireContext(), "Fill Fields", Toast.LENGTH_SHORT).show()
            } else {
                val shared = requireContext().getSharedPreferences("Authentication", MODE_PRIVATE)
                val editor = shared.edit()

                editor.putString("edtFirstName", edtFirstName.text.toString())
                editor.putString("edtLastName", edtLastName.text.toString())
                editor.putString("edtEmail", edtEmail.text.toString())
                editor.putString("edtPassword", edtPassword.text.toString())
                editor.apply()

                parentFragmentManager.beginTransaction()
                    .replace(R.id.mainContainer, PROFILEFragment()).addToBackStack(null).commit()
                edtFirstName.text.clear()
                edtLastName.text.clear()
                edtEmail.text.clear()
                edtPassword.text.clear()
            }
        }
        return root
    }

    /* this function override to use to make permassion
    * requestCode ==(100 or 200)
    * 100 => image
    * 200=> camera    */
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        var imgEditProfile = requireView().findViewById<ImageView>(R.id.imgEditProfile)
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK && requestCode == 100) {
            imgEditProfile.setImageURI(data!!.data)

        } else if (resultCode == Activity.RESULT_OK && requestCode == 200) {
            val bitmab = data!!.extras!!.get("data")
            imgEditProfile.setImageBitmap(bitmab as Bitmap)
        }
    }

    // this the function override to use to display to use camera or images to road (requestCode)
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        when (requestCode) {
            200 -> {
                if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    val camera = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    startActivityForResult(camera, 200)
                } else {
                    Toast.makeText(requireContext(), "Please enable camera permission", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
/*
* لأن SharedPreferences لما تحفظ بنفس الـ key
هو يستبدل القيمة القديمة تلقائيًا
* ما في حذف ولا تحديث خاص
هو لحاله بيستبدل القديم بالجديد
 */