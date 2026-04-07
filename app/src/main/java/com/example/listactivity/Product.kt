package com.example.listactivity

data class Product(
    val name: String,
    val price: Double,
    val type: ProductType
)

enum class ProductType(val displayName: String) {
    TECHNOLOGY("Tecnología"),
    CLOTHING("Ropa"),
    FOOD("Alimentos"),
    HOME("Hogar");

    fun getImageRes(): Int = when (this) {
        TECHNOLOGY -> R.drawable.ic_technology
        CLOTHING -> R.drawable.ic_clothing
        FOOD -> R.drawable.ic_food
        HOME -> R.drawable.ic_home
    }
}
