package com.example.bibliotecaapp.data.model

data class Libro(
    val id: Int? = null,
    val titulo: String,
    val editorial: String,
    val autor: String,
    val anio: Int
)