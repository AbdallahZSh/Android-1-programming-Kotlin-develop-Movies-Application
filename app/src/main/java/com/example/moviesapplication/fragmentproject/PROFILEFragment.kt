package com.example.moviesapplication.fragmentproject

import android.R.attr.bitmap
import android.annotation.SuppressLint
import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.moviesapplication.Autintication.login
import com.example.moviesapplication.R

@Suppress("DEPRECATION")
class PROFILEFragment : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val root = inflater.inflate(R.layout.fragment_p_r_o_f_i_l_e, container, false)
        //identy element
        val edfirstName = root.findViewById<TextView>(R.id.edfirstName)
        val edlastName = root.findViewById<TextView>(R.id.edlastName)
        val txtEmail = root.findViewById<TextView>(R.id.txtEmail)
        val btnEditProfile = root.findViewById<Button>(R.id.btnEditProfile)
        val btnLogout = root.findViewById<TextView>(R.id.btnLogout)
        val imgEditProfile = root.findViewById<ImageView>(R.id.imgEditProfile)

        // Get information Shared Preferences and to display data in profile fragment
        val shared = requireContext().getSharedPreferences("Authentication", MODE_PRIVATE)
        edfirstName.text = shared.getString("firstName", "negative")
        edlastName.text = shared.getString("lastName", "negative")
        txtEmail.text = shared.getString("email", "negative")


        val edtFirstName = shared.getString("edtFirstName", edfirstName.text.toString())
        val edtLastName = shared.getString("edtLastName", edlastName.text.toString())
        val edtEmail = shared.getString("edtEmail", txtEmail.text.toString())
        edfirstName.text = edtFirstName
        edlastName.text = edtLastName
        txtEmail.text = edtEmail

        btnEditProfile.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.mainContainer, EditProfileFragment()).addToBackStack(null)
                .commit()
        }

        /*AlertDialog
        * i use to Alert in log out  */
        btnLogout.setOnClickListener {
            val builder = AlertDialog.Builder(requireContext())
            builder.setIcon(R.drawable.power)
            builder.setTitle("Logout")
            builder.setMessage("Are you sure you want to logout?")
            builder.setPositiveButton("Yes") { dialog, _ ->
                Toast.makeText(requireContext(), "Logged out", Toast.LENGTH_SHORT).show()
                val i = Intent(requireContext(), login::class.java)
                startActivity(i)
                requireActivity().finish()
                dialog.dismiss()
            }
            builder.setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }
            val dialog = builder.create()
            dialog.show()
        }
        return root
    }

    /*menu to top fragment */
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.mainmenu, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    /*result to Selected Options Item in menu of top fragment */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.callMeItem -> {
                Toast.makeText(requireContext(), "اتصل الان", Toast.LENGTH_SHORT).show()
                val i = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0592131087"))
                //i.action=Intent.ACTION_DIAL
                startActivity(i)
                true
            }

            R.id.logoutItem -> {
                Toast.makeText(
                    requireContext(),
                    "The Logout process has been Completed",
                    Toast.LENGTH_SHORT
                ).show()
                val i = Intent(requireContext(), login::class.java)
                startActivity(i)
                requireActivity().finish()
                true
            }
            R.id.shereitem -> {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT,"حمّل التطبيق من هنا 👇\nhttps://play.google.com/store/apps/details?id=${requireContext().packageName}")
                }
                startActivity(Intent.createChooser(intent, "share my app"))
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }


}
