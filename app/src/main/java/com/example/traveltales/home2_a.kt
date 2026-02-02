package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class home2_a : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home3) // ⚡ link to correct layout

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // === Get card index from intent (default -1 if not passed) ===
        val cardIndex = intent.getIntExtra("card_index", -1)

        // === Plan Your Trip button ===
        val buttonPlan = findViewById<Button>(R.id.button)
        buttonPlan.setOnClickListener {
            val intent = Intent(this, bookingform::class.java)
            intent.putExtra("destination_index", cardIndex)
            startActivity(intent)
        }

        // === Bottom Nav ===
        val bottomBar = findViewById<LinearLayout>(R.id.bottomBar)

        val homeLayout = bottomBar.getChildAt(0) as LinearLayout
        homeLayout.setOnClickListener {
            startActivity(Intent(this, home::class.java))
        }

        val exploreLayout = bottomBar.getChildAt(1) as LinearLayout
        exploreLayout.setOnClickListener {
            startActivity(Intent(this, explore_pg::class.java))
        }

        val bookingLayout = bottomBar.getChildAt(2) as LinearLayout
        bookingLayout.setOnClickListener {
            startActivity(Intent(this, mubooking_pg::class.java))
        }

        val profileLayout = bottomBar.getChildAt(3) as LinearLayout
        profileLayout.setOnClickListener {
            startActivity(Intent(this, profile_pg::class.java))
        }

        // === Back button ===
        val backButton = findViewById<ImageView>(R.id.imageView21)
        backButton.setOnClickListener {
            startActivity(Intent(this, home::class.java))
            finish()
        }

        // === Profile icon ===
        val profileIcon = findViewById<ImageView>(R.id.imageView8)
        profileIcon.setOnClickListener {
            startActivity(Intent(this, profile_pg::class.java))
        }
    }
}
