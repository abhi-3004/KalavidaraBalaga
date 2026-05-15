package com.example.kalavidarabalaga

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ArtistAdapter(private val artistList: List<Artist>) :
    RecyclerView.Adapter<ArtistAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val name: TextView = itemView.findViewById(R.id.artistName)

        val type: TextView = itemView.findViewById(R.id.artistType)

        val callButton: Button = itemView.findViewById(R.id.callButton)

        val image: ImageView = itemView.findViewById(R.id.artistImage)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.artist_item, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val artist = artistList[position]

        holder.image.setImageResource(artist.image)

        holder.name.text = artist.name

        holder.type.text = artist.type

        holder.callButton.setOnClickListener {

            val intent = Intent(Intent.ACTION_DIAL)

            intent.data = Uri.parse("tel:${artist.phone}")

            holder.itemView.context.startActivity(intent)
        }

        holder.itemView.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                ArtistDetailActivity::class.java
            )

            intent.putExtra("name", artist.name)

            intent.putExtra("type", artist.type)

            intent.putExtra("district", artist.district)

            intent.putExtra("phone", artist.phone)

            intent.putExtra("equipment", artist.equipment)

            intent.putExtra("videoUrl", artist.videoUrl)

            intent.putExtra("image", artist.image)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {

        return artistList.size
    }
}