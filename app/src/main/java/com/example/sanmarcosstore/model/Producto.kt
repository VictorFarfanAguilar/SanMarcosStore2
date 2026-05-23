package com.example.sanmarcosstore.model

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: String,
    val categoria: String,
    val favorito: Boolean = false
)

// Datos de prueba para la lista
val productosDePrueba = listOf(
    Producto(1, "Botella con awita", "S/ 1.50", "Bebidas", true),
    Producto(2, "Botella con OH ;3", "S/ 8.0", "Bebidas", true),
    Producto(3, "Lapicero", "S/ 1.0", "Articulo"),
    Producto(4, "Lapiz", "S/ 1.0", "Articulo"),
    Producto(5, "Pin UNMSM", "S/ 10.0", "Subenir", true),
    Producto(6, "Mochila UNMSM", "S/ 22.00", "Subenir"),
    Producto(7, "Borrador", "S/ 2.0", "Articulo"),
    Producto(8, "Corrector", "S/ 4.0", "Articulo"),
    //me quede sin ideas :(
    Producto(9, "Paneton UNMSM", "S/ 24.00", "Alimentos")
)