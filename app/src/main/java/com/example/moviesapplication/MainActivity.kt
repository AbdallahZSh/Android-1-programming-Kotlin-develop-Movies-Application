package com.example.moviesapplication

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.moviesapplication.databinding.ActivityMainBinding
import com.example.moviesapplication.fragmentproject.ADDFILMFragment
import com.example.moviesapplication.fragmentproject.HOMEFragment
import com.example.moviesapplication.fragmentproject.PROFILEFragment
import com.example.moviesapplication.fragmentproject.SearchFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    var toolbar: Toolbar? = null //ربط شريط أدوات كرسمي يعني
    private lateinit var binding: ActivityMainBinding  // تعريف ViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        toolbar = findViewById<Toolbar?>(R.id.toolbar)
        setSupportActionBar(toolbar) //toolbar

//        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        binding.bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_home -> {
                    supportFragmentManager.beginTransaction().replace(R.id.mainContainer, HOMEFragment())
                        .commit()
                    true
                }

                R.id.nav_search -> {
                    supportFragmentManager.beginTransaction().replace(R.id.mainContainer, SearchFragment())
                        .commit()
                    true
                }

                R.id.nav_add -> {
                    supportFragmentManager.beginTransaction().replace(R.id.mainContainer, ADDFILMFragment())
                        .commit()
                    true
                }

                R.id.nav_profile -> {
                    supportFragmentManager.beginTransaction().replace(R.id.mainContainer, PROFILEFragment())
                        .commit()
                    true
                }

                else -> false
            }
        }

        supportFragmentManager.beginTransaction().replace(R.id.mainContainer, HOMEFragment())
            .commit()

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

