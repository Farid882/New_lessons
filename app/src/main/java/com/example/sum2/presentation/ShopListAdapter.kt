package com.example.sum2.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.sum2.databinding.ItemShopDisabledBinding
import com.example.sum2.databinding.ItemShopEnabledBinding
import com.example.sum2.domain.ShopItem

class ShopListAdapter : ListAdapter<ShopItem, RecyclerView.ViewHolder>(ShopItemDiff()) {

    var setOnLongClickListener: ((ShopItem) -> Unit)? = null
    var setOnClickListener: ((ShopItem) -> Unit)? = null

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): RecyclerView.ViewHolder {
        val layout = LayoutInflater.from(parent.context)
        return when (viewType) {
            ITEM_SHOP_ENABLED -> {
                val binding = ItemShopEnabledBinding.inflate(layout, parent, false)
                ShopItemEnabledViewHolder(binding)
            }

            else -> {
                val binding = ItemShopDisabledBinding.inflate(layout, parent, false)
                ShopItemDisabledViewHolder(binding)
            }
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int,
    ) {
        // 1. БЕРЁМ данные для этой позиции
        val shopItem = getItem(position)

        // 2. ПОКАЗЫВАЕМ их в нужном ViewHolder
        when (holder) {
            is ShopItemEnabledViewHolder -> holder.bind(shopItem)
            is ShopItemDisabledViewHolder -> holder.bind(shopItem)
        }

        attachClickListeners(holder, shopItem)    //НАСТРАИВАЕМ действия при кликах

    }

    //Вынос кликов в отдельный метод
    private fun attachClickListeners(holder: RecyclerView.ViewHolder, shopItem: ShopItem) {
        with(holder.itemView) {
            setOnClickListener { setOnClickListener?.invoke(shopItem) }
            setOnLongClickListener {
                setOnLongClickListener?.invoke(shopItem)
                true
            }
        }
    }

    override fun getItemViewType(position: Int) = if ((getItem(position).enabled))
        ITEM_SHOP_ENABLED else ITEM_SHOP_DISABLED


    companion object {
        const val ITEM_SHOP_ENABLED = 207
        const val ITEM_SHOP_DISABLED = 309
        const val MAX_PULL_SIZE = 20
    }
}