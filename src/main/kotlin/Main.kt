package com.tienda

import java.util.Locale

private fun readInt(prompt: String): Int {
    while (true) {
        print(prompt)
        val v = readLine()?.trim()?.toIntOrNull()
        if (v != null) return v
        println("  → Ingresa un número válido.")
    }
}

fun main() {
    Locale.setDefault(Locale.US)

    val inventory = Inventory(mutableListOf(
        Product(1, "Café 250g", 3.50),
        Product(2, "Queso 1 lb", 4.75),
        Product(3, "Chocolate", 1.25),
        Product(4, "Harina 1 kg", 2.10)
    ))

    val cart = ShoppingCart()

    while (true) {
        println("\n=== Tienda Kotlin ===")
        println("1) Ver catálogo")
        println("2) Agregar al carrito")
        println("3) Ver carrito")
        println("4) Actualizar/Quitar del carrito")
        println("5) Pagar")
        println("0) Salir")

        when (readInt("Opción: ")) {
            1 -> {
                println("\nCatálogo:")
                inventory.all().forEach { p ->
                    println("${p.id}. ${p.name}  $${"%.2f".format(p.price)}")
                }
            }
            2 -> {
                val id = readInt("ID del producto: ")
                val qty = readInt("Cantidad: ")
                val prod = inventory.findById(id)
                if (prod != null && qty > 0) {
                    cart.add(prod, qty)
                    println("→ Agregado: ${prod.name} x$qty")
                } else println("Entrada inválida.")
            }
            3 -> {
                if (cart.isEmpty()) println("Carrito vacío.")
                else {
                    println("\nCarrito:")
                    cart.list().forEach { ci ->
                        println("${ci.product.name} x${ci.quantity} = $${"%.2f".format(ci.lineTotal())}")
                    }
                    println("Total: $${"%.2f".format(cart.total())}")
                }
            }
            4 -> {
                val id = readInt("ID del producto a actualizar/quitar: ")
                val qty = readInt("Nueva cantidad (0 para quitar): ")
                cart.update(id, qty)
                println("→ Carrito actualizado.")
            }
            5 -> {
                if (cart.isEmpty()) println("No hay nada para pagar.")
                else {
                    println("Total a pagar: $${"%.2f".format(cart.total())}")
                    println("Pago realizado. ¡Gracias!")
                    cart.clear()
                }
            }
            0 -> {
                println("Hasta luego.")
                return
            }
            else -> println("Opción no válida.")
        }
    }
}
