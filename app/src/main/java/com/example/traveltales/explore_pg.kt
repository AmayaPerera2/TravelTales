package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge

class explore_pg : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_explore_pg)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        // ===== Bottom Nav Click Listeners =====
        val bottomBar = findViewById<LinearLayout>(R.id.bottomBar)

        // Home button (index 0)
        val homeLayout = bottomBar.getChildAt(0) as LinearLayout
        homeLayout.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
        }

        // Explore button (index 1) -> Already on explore, maybe scroll or refresh
        val exploreLayout = bottomBar.getChildAt(1) as LinearLayout
        exploreLayout.setOnClickListener {
            // Already here, optionally add action
        }

        // Booking button (index 2)
        val bookingLayout = bottomBar.getChildAt(2) as LinearLayout
        bookingLayout.setOnClickListener {
            val intent = Intent(this, mubooking_pg::class.java)
            startActivity(intent)
        }

        // Profile button (index 3)
        val profileLayout = bottomBar.getChildAt(3) as LinearLayout
        profileLayout.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }

        // ===== Back button click to go home =====
        val backButton = findViewById<ImageView>(R.id.imageView13)
        backButton.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish() // close current activity
        }

        val profileIcon = findViewById<ImageView>(R.id.imageView12)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }
    }
}
