package com.tienda

data class CartItem(
    val product: Product,
    var quantity: Int
) {
    fun lineTotal(): Double = product.price * quantity
}
