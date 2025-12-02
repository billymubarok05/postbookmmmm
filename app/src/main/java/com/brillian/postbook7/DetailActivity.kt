package com.brillian.postbook7

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity




class DetailActivity : AppCompatActivity() {

    private lateinit var imgDetail: ImageView
    private lateinit var titleDetail: TextView
    private lateinit var subTitleDetail: TextView
    private lateinit var dateDetail: TextView
    private lateinit var descDetail: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.apply {
            title = "Book Detail"
            setDisplayHomeAsUpEnabled(true)
        }

        imgDetail = findViewById(R.id.imgDetail)
        titleDetail = findViewById(R.id.titleDetail)
        subTitleDetail = findViewById(R.id.subTitleDetail)
        dateDetail = findViewById(R.id.dateDetail)
        descDetail = findViewById(R.id.descDetail)

        val title = intent.getStringExtra("title") ?: ""
        val date = intent.getStringExtra("date") ?: ""
        val desc = intent.getStringExtra("desc") ?: ""
        val imageRes = intent.getIntExtra("image", 0)

        titleDetail.text = title
        subTitleDetail.text = title   // subtitle = judul kecil di bawah, seperti contoh
        dateDetail.text = date
        descDetail.text = desc

        if (imageRes != 0) {
            imgDetail.setImageResource(imageRes)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
