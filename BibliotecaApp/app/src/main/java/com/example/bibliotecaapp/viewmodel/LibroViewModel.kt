package com.example.bibliotecaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bibliotecaapp.data.api.RetrofitClient
import com.example.bibliotecaapp.data.model.Libro
import com.example.bibliotecaapp.data.repository.LibroRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LibroViewModel : ViewModel() {

    private val repository = LibroRepository(RetrofitClient.api)

    private val _libros = MutableStateFlow<List<Libro>>(emptyList())
    val libros: StateFlow<List<Libro>> = _libros.asStateFlow()

    private val _libro = MutableStateFlow<Libro?>(null)
    val libro: StateFlow<Libro?> = _libro.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun obtenerLibros() {

        viewModelScope.launch {

            try {

                _cargando.value = true
                _error.value = null

                _libros.value = repository.obtenerLibros()

            } catch (e: Exception) {

                _error.value = "Error al conectar con el servidor"

            } finally {

                _cargando.value = false

            }

        }

    }

    fun obtenerLibro(id: Int) {

        viewModelScope.launch {

            try {

                _cargando.value = true
                _error.value = null

                _libro.value = repository.obtenerLibro(id)

            } catch (e: Exception) {

                _error.value = "Error al obtener el libro"

            } finally {

                _cargando.value = false

            }

        }

    }

    fun agregarLibro(libro: Libro) {

        viewModelScope.launch {

            try {

                _cargando.value = true
                _error.value = null

                repository.agregarLibro(libro)

                obtenerLibros()

            } catch (e: Exception) {

                _error.value = "Error al agregar el libro"

            } finally {

                _cargando.value = false

            }

        }

    }

    fun actualizarLibro(id: Int, libro: Libro) {

        viewModelScope.launch {

            try {

                _cargando.value = true
                _error.value = null

                repository.actualizarLibro(id, libro)

                obtenerLibros()

            } catch (e: Exception) {

                _error.value = "Error al actualizar el libro"

            } finally {

                _cargando.value = false

            }

        }

    }

    fun eliminarLibro(id: Int) {

        viewModelScope.launch {

            try {

                _cargando.value = true
                _error.value = null

                repository.eliminarLibro(id)

                obtenerLibros()

            } catch (e: Exception) {

                _error.value = "Error al eliminar el libro"

            } finally {

                _cargando.value = false

            }

        }

    }
}