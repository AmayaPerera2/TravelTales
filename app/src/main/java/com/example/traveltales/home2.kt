package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge

class home2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home2)

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get the clicked card index
        val cardIndex = intent.getIntExtra("card_index", 0)

        // 🚨 Redirect to home3 if Kandy (index 1) is clicked
        if (cardIndex == 1) {
            val intent = Intent(this, home2_a::class.java)
            startActivity(intent)
            finish() // close current activity
            return
        }

        // UI elements
        val imageHeader = findViewById<ImageView>(R.id.image_galle_header)
        val textPlace1 = findViewById<TextView>(R.id.text_galle_fort)
        val imagePlace1 = findViewById<ImageView>(R.id.image_galle_fort)
        val textPlace2 = findViewById<TextView>(R.id.text_unawatuna_beach)
        val imagePlace2 = findViewById<ImageView>(R.id.image_unawatuna_beach)
        val desc1 = findViewById<TextView>(R.id.textView5)
        val desc2 = findViewById<TextView>(R.id.textView6)
        val buttonPlan = findViewById<Button>(R.id.button)

        // Set content based on card index
        when (cardIndex) {
            0 -> { // Galle
                imageHeader.setImageResource(R.drawable.galle)
                textPlace1.text = "📍 Galle Fort"
                imagePlace1.setImageResource(R.drawable.fort)
                textPlace2.text = "📍 Unawatuna Beach"
                imagePlace2.setImageResource(R.drawable.unawatuna)
                desc1.text = "A UNESCO World Heritage site built by the Portuguese and fortified by the Dutch. Walk through charming streets, boutique shops, cafes, and watch the sunset from the ramparts."
                desc2.text = "One of Sri Lanka’s most famous beaches with golden sand and calm turquoise waters — perfect for swimming, snorkeling, and relaxing under palm trees."
            }
            2 -> { // Katharagama
                imageHeader.setImageResource(R.drawable.katharagama)
                textPlace1.text = "📍 Kataragama Temple"
                imagePlace1.setImageResource(R.drawable.katharagama)
                textPlace2.text = "📍 Sella Kataragama"
                imagePlace2.setImageResource(R.drawable.fort)
                desc1.text = "A holy town sacred to Buddhists, Hindus, and Muslims alike."
                desc2.text = "A peaceful shrine near Kataragama dedicated to Lord Ganesha."
            }
            3 -> { // Polonnaruwa
                imageHeader.setImageResource(R.drawable.polonnaruwa)
                textPlace1.text = "📍 Gal Vihara"
                imagePlace1.setImageResource(R.drawable.fort)
                textPlace2.text = "📍 Parakrama Samudra"
                imagePlace2.setImageResource(R.drawable.galle)
                desc1.text = "Gal Vihara is a rock temple of Buddha with beautiful statues."
                desc2.text = "Parakrama Samudra is a large reservoir built by King Parakramabahu I."
            }
        }

        // ===== Plan Your Trip button click =====
        buttonPlan.setOnClickListener {
            val intent = Intent(this, bookingform::class.java)
            intent.putExtra("destination_index", cardIndex)
            startActivity(intent)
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
        val backButton = findViewById<ImageView>(R.id.imageView21)
        backButton.setOnClickListener {
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish()
        }

        val profileIcon = findViewById<ImageView>(R.id.imageView8)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }
    }
}
