package com.example.signupdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    private var failedAttempts = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val savedUsername = intent.extras?.getString("$packageName.username")
        val savedPassword = intent.extras?.getString("$packageName.password")
        if (savedUsername == null || savedPassword == null) {
            finish()
            return
        }

        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val signIn = findViewById<Button>(R.id.submit)

        failedAttempts = savedInstanceState?.getInt(STATE_FAILED_ATTEMPTS) ?: 0
        signIn.isEnabled = failedAttempts < MAX_ATTEMPTS
        signIn.setOnClickListener {
            val correct = username.text.toString().trim() == savedUsername &&
                password.text.toString() == savedPassword

            if (correct) {
                startActivity(Intent(this, SuccessActivity::class.java))
                finish()
                return@setOnClickListener
            }

            failedAttempts++
            val locked = failedAttempts >= MAX_ATTEMPTS
            signIn.isEnabled = !locked
            val message = if (locked) "Failed Login Attempts" else "Login Failed"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(STATE_FAILED_ATTEMPTS, failedAttempts)
        super.onSaveInstanceState(outState)
    }

    private companion object {
        const val MAX_ATTEMPTS = 2
        const val STATE_FAILED_ATTEMPTS = "failed_attempts"
    }
}