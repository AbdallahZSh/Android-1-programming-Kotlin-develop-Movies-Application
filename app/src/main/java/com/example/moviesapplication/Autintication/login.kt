package com.example.moviesapplication.Autintication

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.moviesapplication.MainActivity
import com.example.moviesapplication.R
import com.example.moviesapplication.databinding.ActivityLoginBinding

class login : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "CutPasteId")
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val shered = getSharedPreferences("Authentication", MODE_PRIVATE)
        val resEmail = shered.getString("email", "na;;")
        val resPassword = shered.getString("password", "-1")

        binding.btnLoginPress.setOnClickListener {
            val email = binding.edtEmailPress.text.toString()
            val password = binding.edtPasswordPress.text.toString()

            if (email == resEmail && password == resPassword) {
                val i = Intent(this, MainActivity::class.java)
                startActivity(i)
            } else {
                Toast.makeText(this, "There is No Account for this ${email}", Toast.LENGTH_SHORT)
                    .show()
                binding.edtEmailPress.text.clear()
                binding.edtPasswordPress.text.clear()
            }
        }

        binding.tvCreateAccount.setOnClickListener {
            val i = Intent(this, sign::class.java)
            startActivity(i)
        }
        binding.iconfacebook.setOnClickListener {
           // val facebookUrl = "https://www.facebook.com/share/1GbLEZK1aV/"
            val facebookUrl = "https://www.facebook.com"

            try {
                val intent = Intent(Intent.ACTION_VIEW)
                intent.data = Uri.parse("fb://facewebmodal/f?href=$facebookUrl")
                startActivity(intent)
            } catch (e: Exception) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(facebookUrl))
                startActivity(intent)
            }
        }
        binding.iconGoogle.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com"))
            startActivity(intent)

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}