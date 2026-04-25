package com.example.sum2.presentation

import androidx.lifecycle.ViewModel
import com.example.sum2.data.ShopListRepositoryImpl
import com.example.sum2.domain.DeleteShopItemUseCase
import com.example.sum2.domain.EditeShopItemUseCase
import com.example.sum2.domain.GetShopListUseCase
import com.example.sum2.domain.ShopItem

class MainViewModel : ViewModel() {
    private val repository = ShopListRepositoryImpl

    private val deleteShopItemUseCase= DeleteShopItemUseCase(repository)
    private val editeShopItemUseCase = EditeShopItemUseCase(repository)
    private val getShopListUseCase = GetShopListUseCase(repository)

    var shopList = getShopListUseCase.getShopList()


    fun changeEnableState(shopItem: ShopItem){
        val newItem = shopItem.copy(enabled = !shopItem.enabled)
        editeShopItemUseCase.editeShopItem(newItem)
    }

    fun deleteShopItem(shopItem: ShopItem){
        deleteShopItemUseCase.deleteShopItem(shopItem)
    }
}