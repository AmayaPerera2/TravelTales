package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class onboard1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard1)

        // Next button
        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.setOnClickListener {
            // Next screen
            val intent = Intent(this, onboardscreen2::class.java)
            startActivity(intent)
            finish() // Back press
        }

        // Skip text
        val textSkip = findViewById<TextView>(R.id.text_skip)
        textSkip.setOnClickListener {
            // Login screen
            val intent = Intent(this, login::class.java)
            startActivity(intent)
            finish() // Back press
        }
        // ✅ Back button
        val backBtn = findViewById<ImageView>(R.id.ivBack)
        backBtn.setOnClickListener {
            val intent = Intent(this,LodingScreen::class.java) // loading page
            startActivity(intent)
            finish()
        }
    }
}
