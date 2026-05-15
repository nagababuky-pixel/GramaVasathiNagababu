package com.example.gramavasathi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Link layout
        setContentView(R.layout.activity_main)

        // Find buttons
        val btnViewFarms = findViewById<Button>(R.id.btnViewFarms)
        val btnExperiences = findViewById<Button>(R.id.btnExperiences)
        val btnCulturalGuide = findViewById<Button>(R.id.btnCulturalGuide)
        val btnHost = findViewById<Button>(R.id.btnHost)
        val btnAdminViewBookings = findViewById<Button>(R.id.btnAdminViewBookings)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // Show admin button if logged in as admin
        val pref = getSharedPreferences("USER", MODE_PRIVATE)
        val isAdmin = pref.getBoolean("isAdmin", false)
        if (isAdmin) {
            btnAdminViewBookings.visibility = android.view.View.VISIBLE
        }

        // =========================
        // OPEN FARM LIST
        // =========================
        btnViewFarms.setOnClickListener {
            val intent = Intent(this, FarmListActivity::class.java)
            startActivity(intent)
        }

        // =========================
        // OPEN EXPERIENCES
        // =========================
        btnExperiences.setOnClickListener {
            val intent = Intent(this, ExperienceListActivity::class.java)
            startActivity(intent)
        }

        // =========================
        // OPEN CULTURAL GUIDE
        // =========================
        btnCulturalGuide.setOnClickListener {
            val intent = Intent(this, CulturalGuideActivity::class.java)
            startActivity(intent)
        }

        // =========================
        // OPEN HOST TRAINING
        // =========================
        btnHost.setOnClickListener {
            try {
                val intent = Intent(this, HostTrainingActivity::class.java)
                startActivity(intent)
            } catch (e: Exception) {
                // Safety (in case activity missing)
                Toast.makeText(this, "Host Training not available", Toast.LENGTH_SHORT).show()
            }
        }

        // =========================
        // ADMIN VIEW BOOKINGS
        // =========================
        btnAdminViewBookings.setOnClickListener {
            startActivity(Intent(this, BookingListActivity::class.java))
        }

        // =========================
        // LOGOUT
        // =========================
        btnLogout.setOnClickListener {
            pref.edit().clear().apply()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}