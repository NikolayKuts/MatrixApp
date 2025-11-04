package com.app.presentation.common

import androidx.recyclerview.widget.DiffUtil

object AppItemDiffCallback : DiffUtil.ItemCallback<AppItemUi>() {

    override fun areItemsTheSame(oldItem: AppItemUi, newItem: AppItemUi): Boolean =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: AppItemUi, newItem: AppItemUi): Boolean =
        oldItem == newItem
}
