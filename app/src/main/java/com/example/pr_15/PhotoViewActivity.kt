package com.example.pr_15

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class PhotoViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo_view)

        val photoView = findViewById<ImageView>(R.id.fullPhoto)
        val btnClose = findViewById<Button>(R.id.btnClose)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        val resId = intent.getIntExtra("photoRes", 0)
        if (resId != 0) {
            photoView.setImageResource(resId)
        }

        btnClose.setOnClickListener {
            finish()
        }

        btnDelete.setOnClickListener {
            // Пока просто закрываем
            // Могу сделать реальное удаление — скажи
            finish()
        }
    }
}