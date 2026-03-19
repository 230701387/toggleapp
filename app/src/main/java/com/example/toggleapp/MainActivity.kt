package com.example.toggleapp

import android.os.Bundle
import android.widget.TextView
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toggle = findViewById<ToggleButton>(R.id.toggleButton)
        val textView = findViewById<TextView>(R.id.textMessage)

        toggle.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                textView.visibility = TextView.VISIBLE
            } else {
                textView.visibility = TextView.GONE
            }
        }
    }
}