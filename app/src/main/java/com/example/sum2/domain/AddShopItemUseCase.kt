package com.example.sum2.domain

class AddShopItemUseCase(private val shopListRepository: ShopListRepository) {
    fun addShopItem(shopItem:ShopItem){
        shopListRepository.addShopItem(shopItem)
    }
}