package com.tienda

class Inventory(private val products: MutableList<Product>) {

    fun all(): List<Product> = products.toList()

    fun findById(id: Int): Product? = products.firstOrNull { it.id == id }

    fun add(product: Product) {
        require(findById(product.id) == null) { "Producto duplicado: ${product.id}" }
        products.add(product)
    }
}
