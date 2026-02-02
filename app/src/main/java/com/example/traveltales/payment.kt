package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class payment : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val btnCheckout = findViewById<MaterialButton>(R.id.btnCheckout)

        btnCheckout.setOnClickListener {
            // ✅ After payment go to PaymentSuccess screen
            val intent = Intent(this, paysuccess::class.java)
            startActivity(intent)
            finish()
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
    }
}
