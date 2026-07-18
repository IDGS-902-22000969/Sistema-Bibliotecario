package com.example.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bibliotecaapp.viewmodel.LibroViewModel


@OptIn(ExperimentalMaterial3Api::class)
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


    // BUSCADOR

    var textoBusqueda by remember {
        mutableStateOf("")
    }



    // FILTRO DE LIBROS

    val librosFiltrados = libros.filter {


        it.titulo.contains(
            textoBusqueda,
            ignoreCase = true
        )
                ||
                it.autor.contains(
                    textoBusqueda,
                    ignoreCase = true
                )
                ||
                it.editorial.contains(
                    textoBusqueda,
                    ignoreCase = true
                )


    }



    LaunchedEffect(Unit){

        viewModel.obtenerLibros()

    }



    Scaffold(


        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "📚 Biblioteca"
                    )

                }

            )

        },



        floatingActionButton = {


            FloatingActionButton(

                onClick = {

                    irAgregar()

                }

            ){


                Icon(

                    imageVector = Icons.Default.Add,

                    contentDescription = "Agregar"

                )


            }


        }


    ){ padding ->




        Column(

            modifier = Modifier

                .fillMaxSize()

                .padding(padding)

                .padding(16.dp)

        ){



            // BUSCADOR

            OutlinedTextField(

                value = textoBusqueda,

                onValueChange = {

                    textoBusqueda = it

                },


                label = {

                    Text("Buscar libro")

                },


                leadingIcon = {


                    Icon(

                        imageVector = Icons.Default.Search,

                        contentDescription = "Buscar"

                    )


                },


                modifier = Modifier.fillMaxWidth()


            )



            Spacer(
                Modifier.height(12.dp)
            )





            Button(


                onClick = {

                    viewModel.obtenerLibros()

                },


                modifier = Modifier.fillMaxWidth()


            ){



                Icon(

                    imageVector = Icons.Default.Refresh,

                    contentDescription = null

                )


                Spacer(

                    Modifier.width(8.dp)

                )


                Text("Actualizar lista")


            }




            Spacer(

                Modifier.height(16.dp)

            )





            if(cargando){



                Box(

                    modifier = Modifier.fillMaxWidth(),

                    contentAlignment = Alignment.Center

                ){


                    CircularProgressIndicator()


                }


            }





            error?.let {



                Text(

                    text = it,

                    color = MaterialTheme.colorScheme.error

                )


            }





            if(librosFiltrados.isEmpty() && !cargando){



                Box(

                    modifier = Modifier.fillMaxSize(),

                    contentAlignment = Alignment.Center

                ){



                    Text(

                        text = if(textoBusqueda.isNotEmpty())

                            "No se encontraron libros"

                        else

                            "No hay libros registrados",


                        style = MaterialTheme.typography.titleMedium

                    )


                }


            }







            LazyColumn(


                verticalArrangement = Arrangement.spacedBy(12.dp)


            ){



                items(librosFiltrados){ libro ->




                    Card(


                        modifier = Modifier

                            .fillMaxWidth(),


                        elevation = CardDefaults.cardElevation(

                            defaultElevation = 5.dp

                        )


                    ){



                        Column(


                            modifier = Modifier

                                .padding(16.dp)


                        ){



                            Text(


                                text = libro.titulo,


                                style = MaterialTheme.typography.titleLarge


                            )




                            Spacer(

                                Modifier.height(8.dp)

                            )




                            Text(

                                text = "Autor: ${libro.autor}"

                            )



                            Text(

                                text = "Editorial: ${libro.editorial}"

                            )



                            Text(

                                text = "Año: ${libro.anio}"

                            )





                            Spacer(

                                Modifier.height(15.dp)

                            )





                            Row(


                                modifier = Modifier.fillMaxWidth(),


                                horizontalArrangement = Arrangement.SpaceBetween


                            ){



                                Button(


                                    onClick = {


                                        libro.id?.let {

                                            irEditar(it)

                                        }


                                    }


                                ){



                                    Icon(

                                        Icons.Default.Edit,

                                        contentDescription = null

                                    )


                                    Spacer(

                                        Modifier.width(6.dp)

                                    )


                                    Text("Editar")


                                }





                                Button(


                                    colors = ButtonDefaults.buttonColors(

                                        containerColor = MaterialTheme.colorScheme.error

                                    ),


                                    onClick = {


                                        libroEliminar = libro.id

                                        mostrarDialogo = true


                                    }


                                ){



                                    Icon(

                                        Icons.Default.Delete,

                                        contentDescription = null

                                    )


                                    Spacer(

                                        Modifier.width(6.dp)

                                    )


                                    Text("Eliminar")


                                }



                            }



                        }



                    }



                }



            }



        }




    }








    if(mostrarDialogo){



        AlertDialog(



            onDismissRequest = {


                mostrarDialogo = false


            },



            title = {


                Text("Eliminar libro")


            },



            text = {


                Text(

                    "¿Seguro que deseas eliminar este libro?"

                )


            },



            confirmButton = {



                Button(



                    onClick = {



                        libroEliminar?.let{


                            viewModel.eliminarLibro(it)


                        }


                        mostrarDialogo = false



                    }



                ){



                    Text("Eliminar")


                }



            },



            dismissButton = {



                TextButton(



                    onClick = {


                        mostrarDialogo = false


                    }



                ){


                    Text("Cancelar")


                }


            }



        )



    }



}