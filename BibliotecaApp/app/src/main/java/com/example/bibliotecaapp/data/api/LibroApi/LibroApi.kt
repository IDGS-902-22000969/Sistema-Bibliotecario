package com.example.bibliotecaapp.data.api

import com.example.bibliotecaapp.data.model.Libro
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface LibroApi {

    @GET("libros")
    suspend fun obtenerLibros(): List<Libro>

    @GET("libros/{id}")
    suspend fun obtenerLibro(
        @Path("id") id: Int
    ): Libro

    @POST("libros")
    suspend fun agregarLibro(
        @Body libro: Libro
    ): Libro

    @PUT("libros/{id}")
    suspend fun actualizarLibro(
        @Path("id") id: Int,
        @Body libro: Libro
    ): Libro

    @DELETE("libros/{id}")
    suspend fun eliminarLibro(
        @Path("id") id: Int
    )
}