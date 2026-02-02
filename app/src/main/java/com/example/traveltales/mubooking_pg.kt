package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class mubooking_pg : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mubooking_pg)

        // ===== View More Button =====
        val btnViewMore = findViewById<Button>(R.id.btnViewMore)
        btnViewMore.setOnClickListener {
            val intent = Intent(this, mybooking_pg2::class.java)
            startActivity(intent)
        }

        // ===== Bottom Nav Click Listeners =====
        val bottomBar = findViewById<LinearLayout>(R.id.bottomBar)

        // Home button (index 0)
        val homeLayout = bottomBar.getChildAt(0) as LinearLayout
        homeLayout.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
        }

        // Explore button (index 1)
        val exploreLayout = bottomBar.getChildAt(1) as LinearLayout
        exploreLayout.setOnClickListener {
            val intent = Intent(this, explore_pg::class.java)
            startActivity(intent)
        }

        // Booking button (index 2) -> Already on booking page, optional action
        val bookingLayout = bottomBar.getChildAt(2) as LinearLayout
        bookingLayout.setOnClickListener {
            // Maybe refresh current booking page
        }

        // Profile button (index 3)
        val profileLayout = bottomBar.getChildAt(3) as LinearLayout
        profileLayout.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }

        // ===== Back button click to go home =====
        val backButton = findViewById<ImageView>(R.id.imageView15)
        backButton.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish() // close current activity
        }

        val profileIcon = findViewById<ImageView>(R.id.imageView14)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }
    }
}
