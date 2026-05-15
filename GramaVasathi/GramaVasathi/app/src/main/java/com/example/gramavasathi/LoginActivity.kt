package com.example.gramavasathi

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔄 Check if already logged in
        val pref = getSharedPreferences("USER", MODE_PRIVATE)
        if (pref.getBoolean("isAdmin", false)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        setContentView(R.layout.activity_login)

        val edtUsername = findViewById<EditText>(R.id.edtUsername)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val username = edtUsername.text.toString()
            val password = edtPassword.text.toString()

            // 🔐 SIMPLE ADMIN LOGIN
            if (username == "admin" && password == "1234") {

                // Save login state
                val pref = getSharedPreferences("USER", MODE_PRIVATE)
                pref.edit().putBoolean("isAdmin", true).apply()

                Toast.makeText(this, "Login Success", Toast.LENGTH_SHORT).show()

                // Go to Main Dashboard
                startActivity(Intent(this, MainActivity::class.java))
                finish()

            } else {
                Toast.makeText(this, "Invalid Username or Password", Toast.LENGTH_SHORT).show()
            }
        }
    }
}