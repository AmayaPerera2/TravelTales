package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class editprofile_pg : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editprofile_pg)

        // Save button
        val btnSave = findViewById<Button>(R.id.btnSave)
        btnSave.setOnClickListener {
            // TODO: Save changes to database or shared preferences here

            // Navigate back to profile page
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
            finish() // prevent stacking
        }

        // Close button
        val ivClose = findViewById<ImageView>(R.id.ivClose)
        ivClose.setOnClickListener {
            // Navigate back to profile page
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
            finish()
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
