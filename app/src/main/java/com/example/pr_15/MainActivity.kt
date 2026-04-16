package com.example.pr_15

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Левая иконка (logo) → переход в Profile
        val goProfileLeft = findViewById<ImageView>(R.id.iv_go_profile)
        goProfileLeft.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

    }
}
