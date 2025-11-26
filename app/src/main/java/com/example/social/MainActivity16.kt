package com.example.social


import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class camerainterface : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main16)

        val story = findViewById<CardView>(R.id.camera_capture_button)
        val backtick = findViewById<CardView>(R.id.backtomain)

        // Navigate to StoryPost page after capture
        story.setOnClickListener {
            val intent =
                Intent(this, storypost::class.java) // replace with your story post activity
            startActivity(intent)
        }

        // Navigate back to MainPage
        backtick.setOnClickListener {
            val intent = Intent(this, mainpage::class.java)
            startActivity(intent)
        }
    }
}
