package com.example.bibliotecaapp.data.repository

import com.example.bibliotecaapp.data.api.LibroApi
import com.example.bibliotecaapp.data.model.Libro
import java.io.IOException

class LibroRepository(
    private val api: LibroApi
) {


    suspend fun obtenerLibros(): List<Libro> {

        return try {

            api.obtenerLibros()

        } catch (e: IOException) {

            throw Exception("No hay conexión con el servidor")

        } catch (e: Exception) {

            throw Exception("Error al obtener libros")

        }

    }



    suspend fun obtenerLibro(id: Int): Libro {

        return try {

            api.obtenerLibro(id)

        } catch (e: IOException) {

            throw Exception("No hay conexión con el servidor")

        } catch (e: Exception) {

            throw Exception("Error al cargar el libro")

        }

    }



    suspend fun agregarLibro(libro: Libro): Libro {

        return try {

            api.agregarLibro(libro)

        } catch (e: IOException) {

            throw Exception("No hay conexión con el servidor")

        } catch (e: Exception) {

            throw Exception("Error al agregar libro")

        }

    }



    suspend fun actualizarLibro(
        id: Int,
        libro: Libro
    ): Libro {


        return try {

            api.actualizarLibro(id, libro)

        } catch (e: IOException) {

            throw Exception("No hay conexión con el servidor")

        } catch (e: Exception) {

            throw Exception("Error al actualizar libro")

        }

    }



    suspend fun eliminarLibro(id: Int) {


        try {

            api.eliminarLibro(id)

        } catch (e: IOException) {

            throw Exception("No hay conexión con el servidor")

        } catch (e: Exception) {

            throw Exception("Error al eliminar libro")

        }


    }

}