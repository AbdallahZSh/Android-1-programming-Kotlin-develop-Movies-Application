package com.example.moviesapplication.Autintication

import android.content.Intent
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
import com.example.moviesapplication.databinding.ActivitySignBinding

class sign : AppCompatActivity() {
    private lateinit var binding: ActivitySignBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySignBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnLoginsignUp.setOnClickListener {
            val firstName = binding.etfirstName.text.toString()
            val lastName = binding.etlaststName.text.toString()
            val email = binding.edtEmailsignUp.text.toString()
            val password = binding.edtPasswordsignUp.text.toString()

            val shered = getSharedPreferences("Authentication", MODE_PRIVATE)
            val editor = shered.edit()
            editor.putString("firstName", firstName)
            editor.putString("lastName", lastName)
            editor.putString("email", email)
            editor.putString("password", password)
            //editor.apply()
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please, Email or Password is Empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val b = editor.commit()
            if (b) {
                Toast.makeText(applicationContext, "Data Added Successfully", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, login::class.java))
                finish()
            } else {
                Toast.makeText(applicationContext, "Failed Add ", Toast.LENGTH_SHORT).show()
            }

        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}