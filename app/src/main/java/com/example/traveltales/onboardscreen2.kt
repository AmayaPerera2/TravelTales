package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class onboardscreen2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboardscreen2)

        // Next button → Go to onboard3
        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.setOnClickListener {
            val intent = Intent(this, onboardscreen3::class.java)
            startActivity(intent)
            finish()
        }

        // Back button → Go to onboard1
        val btnBack = findViewById<ImageView>(R.id.imageView3)
        btnBack.setOnClickListener {
            val intent = Intent(this, onboard1::class.java)
            startActivity(intent)
            finish()
        }

        // Skip text → Go to Login
        val tvSkip = findViewById<TextView>(R.id.tvSkip)
        tvSkip.setOnClickListener {
            val intent = Intent(this, login::class.java)
            startActivity(intent)
            finish()
        }
    }
}
