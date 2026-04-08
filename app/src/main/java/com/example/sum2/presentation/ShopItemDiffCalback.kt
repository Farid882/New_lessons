package com.example.sum2.presentation

import androidx.recyclerview.widget.DiffUtil
import com.example.sum2.domain.ShopItem

class ShopItemDiff : DiffUtil.ItemCallback<ShopItem>() {
    override fun areItemsTheSame(
        oldItem: ShopItem,
        newItem: ShopItem,
    ) = oldItem.id == newItem.id


    override fun areContentsTheSame(
        oldItem: ShopItem,
        newItem: ShopItem,
    ) = oldItem == newItem
}