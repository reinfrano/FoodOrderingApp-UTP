package com.example.utp

data class MenuItem(
    val id: Int,
    val name: String,
    val price: Int,
    val quantity: Int = 0
)

fun getDummyMenu() = listOf(
    MenuItem(1, "Nasi Goreng Spesial", 15000),
    MenuItem(2, "Mie Ayam Bakso", 12000),
    MenuItem(3, "Ayam Geprek", 13000),
    MenuItem(4, "Es Teh Manis", 3000)
)