package com.example.bibliotecaapp.utils

fun validarTitulo(titulo: String): String? {
    return when {
        titulo.isBlank() -> "El título es obligatorio"
        titulo.length < 3 -> "El título debe tener mínimo 3 caracteres"
        else -> null
    }
}


fun validarAutor(autor: String): String? {
    return when {
        autor.isBlank() -> "El autor es obligatorio"
        autor.length < 3 -> "El autor debe tener mínimo 3 caracteres"
        else -> null
    }
}


fun validarAnio(anio: String): String? {
    return when {
        anio.isBlank() -> "El año es obligatorio"
        anio.toIntOrNull() == null -> "El año debe ser numérico"
        anio.toInt() < 1000 -> "Año inválido"
        anio.toInt() > 2026 -> "El año no puede ser mayor al actual"
        else -> null
    }
}


fun validarISBN(isbn: String): String? {
    return when {
        isbn.isBlank() -> "El ISBN es obligatorio"
        isbn.length < 10 -> "El ISBN debe tener mínimo 10 caracteres"
        else -> null
    }
}