package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class mybooking_pg2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mybooking_pg2)

        // Back to booking page button
        val btnBack = findViewById<Button>(R.id.btnBackToPage)
        btnBack.setOnClickListener {
            val intent = Intent(this, mubooking_pg::class.java)
            startActivity(intent)
            finish() // so it doesn’t stack
        }
        // ===== Back button click to go home =====
        val backButton = findViewById<ImageView>(R.id.imageView17)
        backButton.setOnClickListener {
            val intent = Intent(this, mubooking_pg::class.java)
            startActivity(intent)
            finish() // close current activity
        }

        val profileIcon = findViewById<ImageView>(R.id.imageView16)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }
    }
}
