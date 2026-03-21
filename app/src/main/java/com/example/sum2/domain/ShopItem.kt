package com.example.sum2.domain

data class ShopItem(
    val name: String,
    val enabled: Boolean,
    val count:Int,
    var id:Int = UNDEFINED_ID
){
    companion object{
        const val UNDEFINED_ID = -1
    }
}


