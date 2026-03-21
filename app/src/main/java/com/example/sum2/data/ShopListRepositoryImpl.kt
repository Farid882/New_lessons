package com.example.sum2.data

import androidx.lifecycle.LiveData
import com.example.sum2.domain.ShopItem
import com.example.sum2.domain.ShopListRepository

class ShopListRepositoryImpl: ShopListRepository {
    override fun addShopItem(shopItem: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun deleteShopItem(shopItem: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun editeShopItem(shopItem: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun getShopItem(shopItemId: ShopItem) {
        TODO("Not yet implemented")
    }

    override fun getShopList(shopItem: ShopItem): LiveData<List<ShopItem>> {
        TODO("Not yet implemented")
    }
}