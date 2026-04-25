package com.example.sum2.domain

class EditeShopItemUseCase (private val shopListRepository: ShopListRepository){
    fun editeShopItem(shopItem: ShopItem){
        shopListRepository.editeShopItem(shopItem)
    }
}