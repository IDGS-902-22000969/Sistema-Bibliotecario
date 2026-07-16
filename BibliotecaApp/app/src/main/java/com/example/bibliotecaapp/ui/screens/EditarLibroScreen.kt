package com.example.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bibliotecaapp.data.model.Libro
import com.example.bibliotecaapp.viewmodel.LibroViewModel

@Composable
fun EditarLibroScreen(
    id: Int,
    regresar: () -> Unit,
    viewModel: LibroViewModel = viewModel()
) {

    val libro by viewModel.libro.collectAsState()
    val cargando by viewModel.cargando.collectAsState()
    val error by viewModel.error.collectAsState()

    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var editorial by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.obtenerLibro(id)
    }

    LaunchedEffect(libro) {

        libro?.let {

            titulo = it.titulo
            autor = it.autor
            editorial = it.editorial
            anio = it.anio.toString()

        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Editar libro",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (cargando) {
            CircularProgressIndicator()
        }

        error?.let {
            Text(text = it)
        }

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = editorial,
            onValueChange = { editorial = it },
            label = { Text("Editorial") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = anio,
            onValueChange = { anio = it },
            label = { Text("Año") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (
                    titulo.isNotBlank() &&
                    autor.isNotBlank() &&
                    editorial.isNotBlank() &&
                    anio.toIntOrNull() != null
                ) {

                    val libroActualizado = Libro(
                        id = id,
                        titulo = titulo,
                        autor = autor,
                        editorial = editorial,
                        anio = anio.toInt()
                    )

                    viewModel.actualizarLibro(id, libroActualizado)

                    regresar()

                }

            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("Actualizar")

        }

    }

}