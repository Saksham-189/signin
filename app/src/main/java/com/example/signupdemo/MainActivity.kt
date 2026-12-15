package com.example.signupdemo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)

        findViewById<Button>(R.id.submit).setOnClickListener {
            val user = username.text.toString().trim()
            val pass = password.text.toString()

            if (user.isEmpty()) {
                username.error = "Enter a username"
                return@setOnClickListener
            }

            val valid = pass.length >= 8 &&
                    pass.any { it.isUpperCase() } &&
                    pass.any { it.isLowerCase() } &&
                    pass.any { it.isDigit() } &&
                    Regex("""[\p{P}\p{S}]""").containsMatchIn(pass)

            if (!valid) {
                password.error = "Use 8+ characters, uppercase, lowercase, a number, and a symbol"
                return@setOnClickListener
            }

            val data = Bundle().apply {
                putString("$packageName.username", user)
                putString("$packageName.password", pass)
            }

            startActivity(Intent(this, LoginActivity::class.java).putExtras(data))
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}