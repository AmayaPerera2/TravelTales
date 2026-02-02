package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class onboardscreen3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboardscreen3)

        val btnNext = findViewById<Button>(R.id.button3)
        val btnBack = findViewById<ImageView>(R.id.imageView5) // <-- FIX: ImageView wage gatta

        // Next -> login
        btnNext.setOnClickListener {
            val intent = Intent(this, login::class.java)
            startActivity(intent)
            finish()
        }

        // Back -> onboardscreen2
        btnBack.setOnClickListener {
            val intent = Intent(this, onboardscreen2::class.java)
            startActivity(intent)
            finish()
        }
    }
}
