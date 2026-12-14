
package com.example.myapplication

import android.content.Intent
import android.os.Bundle
<<<<<<< HEAD
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var ed1: EditText
    private lateinit var ed2: EditText
    private lateinit var btn1: Button

    private lateinit var sp: android.content.SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize SharedPreferences
        sp = getSharedPreferences("LoginData", MODE_PRIVATE)

        // Check login status
        if (sp.getBoolean("isLoggedIn", false)) {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        // Connect XML components
        ed1 = findViewById(R.id.ed1)
        ed2 = findViewById(R.id.ed2)
        btn1 = findViewById(R.id.btn1)

        // Login button click
        btn1.setOnClickListener {

            val user = ed1.text.toString().trim()
            val pass = ed2.text.toString().trim()

            if (user.isEmpty() || pass.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter username and password",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (user == "hari" && pass == "hari") {

                // Save login status
                sp.edit()
                    .putBoolean("isLoggedIn", true)
                    .apply()

                Toast.makeText(
                    this,
                    "Login Successful",
                    Toast.LENGTH_SHORT
                ).show()

                // Open HomeActivity
                val intent = Intent(this, HomeActivity::class.java)
                startActivity(intent)
                finish()

            } else {

                Toast.makeText(
                    this,
                    "Invalid Username or Password",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
=======
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // Open Customer Activity
        val intent = Intent(this, CustomerActivity::class.java)
        startActivity(intent)
        finish()
>>>>>>> 9b6ef0be1711c8537e82b9c0414f223bee0e7b3b
    }
}
