package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge
import com.google.android.material.card.MaterialCardView
import androidx.core.widget.NestedScrollView


class home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val scrollView = findViewById<NestedScrollView>(R.id.scroll)
        scrollView.isSmoothScrollingEnabled = true


        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val gridLayout = findViewById<GridLayout>(R.id.grid)

        for (i in 0 until gridLayout.childCount) {
            val card = gridLayout.getChildAt(i) as MaterialCardView
            card.setOnClickListener {
                if (i == 1) {
                    // Kandy card (2nd card) → Go to home3
                    val intent = Intent(this, home2_a::class.java)
                    startActivity(intent)
                } else {
                    // All other cards → Go to home2
                    val intent = Intent(this, home2::class.java)
                    intent.putExtra("card_index", i)
                    startActivity(intent)
                }
            }
        }



        // ===== Bottom Nav Click Listeners =====
        val bottomBar = findViewById<LinearLayout>(R.id.bottomBar)

        // Explore button is the 2nd child (index 1)
        val exploreLayout = bottomBar.getChildAt(1) as LinearLayout
        exploreLayout.setOnClickListener {
            val intent = Intent(this, explore_pg::class.java)
            startActivity(intent)
        }

        // Optionally, you can also handle Home, Booking, Profile clicks similarly
        val homeLayout = bottomBar.getChildAt(0) as LinearLayout
        homeLayout.setOnClickListener {
            // Already on home, maybe scroll to top or refresh
        }

        val bookingLayout = bottomBar.getChildAt(2) as LinearLayout
        bookingLayout.setOnClickListener {
            // Navigate to booking activity
            val intent = Intent(this, mubooking_pg::class.java)
            startActivity(intent)
        }

        val profileLayout = bottomBar.getChildAt(3) as LinearLayout
        profileLayout.setOnClickListener {
            // Navigate to profile activity
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }

        // ===== Top Right Profile Icon (imageView11) =====
        val profileIcon = findViewById<ImageView>(R.id.imageView11)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }

        // ===== Top Left Back Icon (imageView20) =====
        val backIcon = findViewById<ImageView>(R.id.imageView20)
        backIcon.setOnClickListener {
            onBackPressedDispatcher.onBackPressed() // go to previous activity
        }
    }
}
