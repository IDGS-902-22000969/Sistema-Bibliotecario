package com.example.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bibliotecaapp.viewmodel.LibroViewModel

@Composable
fun ListaLibrosScreen(
    irAgregar: () -> Unit,
    irEditar: (Int) -> Unit,
    viewModel: LibroViewModel = viewModel()
) {

    val libros by viewModel.libros.collectAsState()
    val cargando by viewModel.cargando.collectAsState()
    val error by viewModel.error.collectAsState()

    var mostrarDialogo by remember {
        mutableStateOf(false)
    }

    var libroEliminar by remember {
        mutableStateOf<Int?>(null)
    }

    LaunchedEffect(Unit) {
        viewModel.obtenerLibros()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = { irAgregar() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar libro")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                viewModel.obtenerLibros()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Actualizar lista")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (cargando) {
            CircularProgressIndicator()
        }

        error?.let {
            Text(text = it)
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(libros) { libro ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(text = libro.titulo)

                        Text(text = "Autor: ${libro.autor}")

                        Text(text = "Editorial: ${libro.editorial}")

                        Text(text = "Año: ${libro.anio}")

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                irEditar(libro.id!!)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Editar")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                libroEliminar = libro.id
                                mostrarDialogo = true
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Eliminar")
                        }

                    }

                }

            }

        }

    }

    if (mostrarDialogo) {

        AlertDialog(
            onDismissRequest = {
                mostrarDialogo = false
            },
            title = {
                Text("Eliminar libro")
            },
            text = {
                Text("¿Deseas eliminar este libro?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        libroEliminar?.let {
                            viewModel.eliminarLibro(it)
                        }
                        mostrarDialogo = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarDialogo = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )

    }
}