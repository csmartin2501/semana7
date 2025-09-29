package com.example.semana7as

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUser = findViewById<EditText>(R.id.etUser)
        val etPass = findViewById<EditText>(R.id.etPass)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        val prefs = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

        btnLogin.setOnClickListener {
            val editor = prefs.edit()
            editor.putString("usuario", etUser.text.toString())
            editor.apply()

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
