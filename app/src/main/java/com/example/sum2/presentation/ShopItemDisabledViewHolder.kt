package com.example.sum2.presentation

import androidx.recyclerview.widget.RecyclerView
import com.example.sum2.databinding.ItemShopDisabledBinding
import com.example.sum2.domain.ShopItem

class ShopItemDisabledViewHolder(
    private val binding: ItemShopDisabledBinding,
) : RecyclerView.ViewHolder(binding.root) {
    fun bind(item: ShopItem) {
        binding.tvName.text = item.name
        binding.tvCount.text = item.count.toString()
    }
}