package com.example.androidjetpack.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.androidjetpack.R
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.helpers.ImageManager

class PeliculasPagingAdapter(private val listener: PeliculaClickListener) :
    PagingDataAdapter<Pelicula, PeliculasPagingAdapter.MovieViewHolder>(diffCallback = Pelicula.diffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        return MovieViewHolder(
            LayoutInflater
                .from(parent.context)
                .inflate(R.layout.item_pelicula, parent, false)
        ).apply {
            itemView.setOnClickListener {
                getItem(adapterPosition)?.let { pelicula ->
                    listener.onClick(
                        pelicula
                    )
                }
            }
        }
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        getItem(position)?.let {
            ImageManager.loadImage(it.imagen, holder.imageViewThumbnail)
        }
    }

    class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewThumbnail: ImageView = itemView.findViewById(R.id.imageViewThumbnail)
    }

    fun interface PeliculaClickListener {
        fun onClick(pelicula: Pelicula)
    }
}
