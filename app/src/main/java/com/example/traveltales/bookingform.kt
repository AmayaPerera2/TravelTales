package com.example.traveltales

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class bookingform : AppCompatActivity() {

    private lateinit var etDate: EditText
    private lateinit var btnBookNow: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bookingform)

        etDate = findViewById(R.id.etDate)
        btnBookNow = findViewById(R.id.btnBook)

        // Open Date Picker
        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(this, { _, y, m, d ->
                etDate.setText("$d/${m + 1}/$y")
            }, year, month, day)

            datePicker.show()
        }

        //  Book Now → BookingSummary
        btnBookNow.setOnClickListener {
            val selectedDate = etDate.text.toString()

            val intent = Intent(this, bookingsummary::class.java)
            intent.putExtra("BOOKING_DATE", selectedDate) // Pass date to summary page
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
        val backButton = findViewById<ImageView>(R.id.imageView26)
        backButton.setOnClickListener {
            val intent = Intent(this, home2::class.java)
            startActivity(intent)
            finish() // close current activity
        }

        val profileIcon = findViewById<ImageView>(R.id.ivProfile)
        profileIcon.setOnClickListener {
            val intent = Intent(this, profile_pg::class.java)
            startActivity(intent)
        }
    }
}
