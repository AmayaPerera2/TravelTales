package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class bookingsummary : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bookingsummary)

        val checkBox = findViewById<CheckBox>(R.id.checkBox)
        val btnPay = findViewById<Button>(R.id.button4)

        btnPay.setOnClickListener {
            if (checkBox.isChecked) {
                // ✅ Navigate to Payment page
                val intent = Intent(this, payment::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please confirm your booking first", Toast.LENGTH_SHORT).show()
            }
        }

        // ===== Bottom Nav Click Listeners =====
        val bottomBar = findViewById<LinearLayout>(R.id.bottomBar)

        val homeLayout = bottomBar.getChildAt(0) as LinearLayout
        homeLayout.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
        }

        val exploreLayout = bottomBar.getChildAt(1) as LinearLayout
        exploreLayout.setOnClickListener {
            val intent = Intent(this, explore_pg::class.java)
            startActivity(intent)
        }

        val bookingLayout = bottomBar.getChildAt(2) as LinearLayout
        bookingLayout.setOnClickListener {
            val intent = Intent(this, mubooking_pg::class.java)
            startActivity(intent)
        }

        val profileLayout = bottomBar.getChildAt(3) as LinearLayout
        profileLayout.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }

        // ===== Back button click to go home =====
        val backButton = findViewById<ImageView>(R.id.imageView19)
        backButton.setOnClickListener {
            val intent = Intent(this, bookingform::class.java)
            startActivity(intent)
            finish() // close current activity
        }

        val profileIcon = findViewById<ImageView>(R.id.imageView18)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }
    }
}
