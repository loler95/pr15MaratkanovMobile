package com.example.pr_15

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logoContainer = findViewById<LinearLayout>(R.id.logoContainer)
        val content = findViewById<LinearLayout>(R.id.contentContainer)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvRegister = findViewById<TextView>(R.id.tvRegister)

        logoContainer.animate()
            .translationY(-350f)
            .setDuration(800)
            .setStartDelay(300)
            .withEndAction {
                content.visibility = View.VISIBLE
                content.alpha = 0f
                content.animate()
                    .alpha(1f)
                    .setDuration(700)
                    .start()
            }
            .start()

        btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        tvRegister.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}