package com.example.social

import android.widget.ImageView
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class highlights : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main13)
        val clos=findViewById<ImageView>(R.id.highlightsclose)
        clos.setOnClickListener {
            val intent = Intent(this, profileview::class.java) // Replace with your home activity
            startActivity(intent)
            finish()
        }

    }
}