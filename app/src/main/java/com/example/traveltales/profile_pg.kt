package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class profile_pg : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile_pg)

        // ===== Logout Button =====
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            val intent = Intent(this, login::class.java)
            startActivity(intent)
            finish() // prevent stacking
        }

        // ===== Edit Profile Click =====
        val editProfileRow = findViewById<LinearLayout>(R.id.editProfileRow) // Make sure this id exists in XML
        editProfileRow.setOnClickListener {
            val intent = Intent(this, editprofile_pg::class.java)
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

        // Booking button (index 2)
        val bookingLayout = bottomBar.getChildAt(2) as LinearLayout
        bookingLayout.setOnClickListener {
            val intent = Intent(this, mubooking_pg::class.java)
            startActivity(intent)
        }

        // Profile button (index 3) -> Already on profile page, optional action
        val profileLayout = bottomBar.getChildAt(3) as LinearLayout
        profileLayout.setOnClickListener {
            // Already here, maybe refresh profile
        }
    }
}
