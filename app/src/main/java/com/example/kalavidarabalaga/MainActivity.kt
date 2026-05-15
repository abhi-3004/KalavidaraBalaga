package com.example.kalavidarabalaga

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var artistAdapter: ArtistAdapter

    private val artistList = mutableListOf<Artist>()
    private val filteredList = mutableListOf<Artist>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        artistAdapter = ArtistAdapter(filteredList)

        recyclerView.adapter = artistAdapter

        val searchBar = findViewById<EditText>(R.id.searchBar)

        searchBar.addTextChangedListener(object : TextWatcher {

            override fun afterTextChanged(s: Editable?) {}

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                val searchText = s.toString().lowercase()

                filteredList.clear()

                for (artist in artistList) {

                    if (artist.name.lowercase().contains(searchText)) {
                        filteredList.add(artist)
                    }
                }

                artistAdapter.notifyDataSetChanged()
            }
        })

        val districtSpinner = findViewById<Spinner>(R.id.districtSpinner)

        val districts = listOf(
            "All",
            "Bengaluru",
            "Mysuru",
            "Shivamogga"
        )

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            districts
        )

        districtSpinner.adapter = spinnerAdapter

        districtSpinner.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    val selectedDistrict = districts[position]

                    filteredList.clear()

                    for (artist in artistList) {

                        if (selectedDistrict == "All" ||
                            artist.district == selectedDistrict
                        ) {

                            filteredList.add(artist)
                        }
                    }

                    artistAdapter.notifyDataSetChanged()
                }

                override fun onNothingSelected(
                    parent: android.widget.AdapterView<*>?
                ) {
                }
            }

        loadArtists()
    }

    private fun loadArtists() {

        val db = FirebaseFirestore.getInstance()

        db.collection("artists")
            .get()
            .addOnSuccessListener { result ->

                artistList.clear()
                filteredList.clear()

                for (document in result) {

                    val name = document.getString("name") ?: ""

                    val type = document.getString("type") ?: ""

                    val district = document.getString("district") ?: ""

                    val phone = document.getString("phone") ?: ""

                    val equipment = document.getString("equipment") ?: ""

                    val videoUrl = document.getString("videoUrl") ?: ""

                    val image = when {

                        type.contains("dollu", true) -> R.drawable.dollu

                        type.contains("pooja", true) -> R.drawable.pooja

                        type.contains("goravara", true) -> R.drawable.goravara

                        else -> R.drawable.ic_launcher_foreground
                    }
                    val artist = Artist(
                        name,
                        type,
                        phone,
                        district,
                        equipment,
                        videoUrl,
                        image
                    )

                    artistList.add(artist)
                    filteredList.add(artist)
                }

                artistAdapter.notifyDataSetChanged()
            }
    }
}