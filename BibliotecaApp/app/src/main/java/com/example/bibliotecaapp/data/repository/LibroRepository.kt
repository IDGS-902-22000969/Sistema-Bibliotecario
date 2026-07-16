package com.example.bibliotecaapp.data.repository

import com.example.bibliotecaapp.data.api.LibroApi
import com.example.bibliotecaapp.data.model.Libro

class LibroRepository(
    private val api: LibroApi
) {

    suspend fun obtenerLibros(): List<Libro> {
        return api.obtenerLibros()
    }

    suspend fun obtenerLibro(id: Int): Libro {
        return api.obtenerLibro(id)
    }

    suspend fun agregarLibro(libro: Libro): Libro {
        return api.agregarLibro(libro)
    }

    suspend fun actualizarLibro(id: Int, libro: Libro): Libro {
        return api.actualizarLibro(id, libro)
    }

    suspend fun eliminarLibro(id: Int) {
        api.eliminarLibro(id)
    }
}