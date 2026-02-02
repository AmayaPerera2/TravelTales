package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class LodingScreen : AppCompatActivity() {

    private val splashDelayMs = 4500L  // 1.5 seconds
    private val handler = Handler(Looper.getMainLooper())
    private val goNext = Runnable {
        // After delay, go to onboard1
        startActivity(Intent(this, onboard1::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loding_screen)
        handler.postDelayed(goNext, splashDelayMs)
    }

    override fun onDestroy() {
        handler.removeCallbacks(goNext)
        super.onDestroy()
    }
}
