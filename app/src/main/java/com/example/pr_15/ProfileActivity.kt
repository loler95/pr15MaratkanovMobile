package com.example.pr_15

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Подключаем фото
        val photo1 = findViewById<ImageView>(R.id.photo1)
        val photo2 = findViewById<ImageView>(R.id.photo2)
        val photo3 = findViewById<ImageView>(R.id.photo3)
        val photo4 = findViewById<ImageView>(R.id.photo4)
        val photo5 = findViewById<ImageView>(R.id.photo5)
        val goMain = findViewById<ImageView>(R.id.iv_go_main)

        goMain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // Обработчики кликов
        photo1.setOnClickListener { openPhoto(R.drawable.photo1) }
        photo2.setOnClickListener { openPhoto(R.drawable.photo2) }
        photo3.setOnClickListener { openPhoto(R.drawable.photo3) }
        photo4.setOnClickListener { openPhoto(R.drawable.photo4) }
        photo5.setOnClickListener { openPhoto(R.drawable.photo5) }
    }

    private fun openPhoto(resId: Int) {
        val intent = Intent(this, PhotoViewActivity::class.java)
        intent.putExtra("photoRes", resId)
        startActivity(intent)
    }
}