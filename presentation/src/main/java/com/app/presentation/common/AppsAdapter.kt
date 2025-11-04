package com.app.presentation.common

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.LayoutRes
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.app.presentation.R
import com.bumptech.glide.Glide

class AppsAdapter(
    @LayoutRes private val layoutResId: Int,
    private val onFavoriteClicked: (AppItemUi) -> Unit
) : ListAdapter<AppItemUi, AppsAdapter.AppViewHolder>(AppItemDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(layoutResId, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val imageViewAppIcon: ImageView = itemView.findViewById(R.id.imageViewAppIcon)
        private val textViewAppName: TextView = itemView.findViewById(R.id.textViewAppName)
        private val buttonFavorite: ImageView = itemView.findViewById(R.id.favoriteIcon)

        fun bind(appItemUi: AppItemUi) {
            textViewAppName.text = appItemUi.name

            Glide.with(imageViewAppIcon)
                .load(appItemUi.artworkUrl100)
                .into(imageViewAppIcon)

            val tintColor = if (appItemUi.isFavorite) Color.RED else Color.GRAY
            buttonFavorite.setImageResource(R.drawable.ic_favorite)
            buttonFavorite.imageTintList = ColorStateList.valueOf(tintColor)

            buttonFavorite.setOnClickListener {
                onFavoriteClicked(appItemUi)
            }
        }
    }
}