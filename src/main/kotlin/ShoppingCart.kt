package com.tienda

class ShoppingCart {
    private val items = linkedMapOf<Int, CartItem>() // Mapa (colección) id -> item

    fun add(product: Product, qty: Int) {
        val q = qty.coerceAtLeast(1)
        items.merge(product.id, CartItem(product, q)) { existing, _ ->
            existing.apply { quantity += q }
        }
    }

    fun update(productId: Int, qty: Int) {
        if (qty <= 0) items.remove(productId) else items[productId]?.quantity = qty
    }

    fun remove(productId: Int) { items.remove(productId) }

    fun list(): List<CartItem> = items.values.toList()

    fun total(): Double = items.values.sumOf { it.lineTotal() }

    fun clear() = items.clear()

    fun isEmpty(): Boolean = items.isEmpty()
}
