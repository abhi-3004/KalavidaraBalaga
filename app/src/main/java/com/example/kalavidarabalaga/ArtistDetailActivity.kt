package com.example.kalavidarabalaga

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ArtistDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_artist_detail)

        val image = findViewById<ImageView>(R.id.detailImage)
        val name = findViewById<TextView>(R.id.detailName)
        val type = findViewById<TextView>(R.id.detailType)
        val district = findViewById<TextView>(R.id.detailDistrict)
        val phone = findViewById<TextView>(R.id.detailPhone)
        val equipment = findViewById<TextView>(R.id.detailEquipment)
        val videoButton = findViewById<Button>(R.id.videoButton)

        name.text = intent.getStringExtra("name")
        type.text = "Type: " + intent.getStringExtra("type")
        district.text = "District: " + intent.getStringExtra("district")
        phone.text = "Phone: " + intent.getStringExtra("phone")
        equipment.text = "Equipment: " + intent.getStringExtra("equipment")

        val imageRes = intent.getIntExtra("image", 0)
        image.setImageResource(imageRes)

        val videoUrl = intent.getStringExtra("videoUrl")

        videoButton.setOnClickListener {
            val videoIntent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
            startActivity(videoIntent)
        }
    }
}