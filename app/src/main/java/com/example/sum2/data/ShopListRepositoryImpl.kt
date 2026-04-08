package com.example.sum2.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.sum2.domain.ShopItem
import com.example.sum2.domain.ShopListRepository

object ShopListRepositoryImpl : ShopListRepository {
    private val shopList = sortedSetOf<ShopItem>({o1,o2->o1.id.compareTo(o2.id)})
    private val shopListLD = MutableLiveData<List<ShopItem>>()
    private var autoincrement = 0

    init {
        for (i in 0..1000){
            val item = ShopItem("ShopItem ",true,i)
            addShopItem(item)
        }
    }

    override fun addShopItem(shopItem: ShopItem) {
        if (shopItem.id == ShopItem.UNDEFINED_ID) {
            shopItem.id = autoincrement++
        }
        shopList.add(shopItem)
        updateLD()
    }

    override fun deleteShopItem(shopItem: ShopItem) {
         shopList.remove(shopItem)
        updateLD()
    }

    override fun editeShopItem(shopItem: ShopItem) {
        val oldElement = getShopItem(shopItem.id)
        shopList.remove(oldElement)
        addShopItem(shopItem)
    }

    override fun getShopItem(shopItemId: Int): ShopItem {
        return shopList.find {
            it.id == shopItemId
        } ?: throw RuntimeException(
            "element with id $shopItemId not found"
        )
    }

    override fun getShopList(): LiveData<List<ShopItem>> {
        return shopListLD
    }

    fun updateLD(){
        shopListLD.value=shopList.toList()
    }
}