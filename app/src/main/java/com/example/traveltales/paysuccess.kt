package com.example.traveltales

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class paysuccess : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_paysuccess)

        val btnOk = findViewById<Button>(R.id.btnOk)

        btnOk.setOnClickListener {
            // ✅ Go back to Home page
            val intent = Intent(this, home::class.java)
            startActivity(intent)
            finish()
        }
    }
}
