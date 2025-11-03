package com.app.presentation.home

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.app.presentation.R
import com.bumptech.glide.Glide

class TopFreeAppsAdapter(
    private val onFavoriteClicked: (AppItemUi) -> Unit
) : RecyclerView.Adapter<TopFreeAppsAdapter.TopFreeAppViewHolder>() {

    private val items: MutableList<AppItemUi> = mutableListOf()

    fun submitList(apps: List<AppItemUi>) {
        items.clear()
        items.addAll(apps)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TopFreeAppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_free, parent, false)

        return TopFreeAppViewHolder(view)
    }

    override fun onBindViewHolder(holder: TopFreeAppViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class TopFreeAppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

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
