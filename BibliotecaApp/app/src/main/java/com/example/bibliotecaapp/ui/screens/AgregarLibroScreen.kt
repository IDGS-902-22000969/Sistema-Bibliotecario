package com.example.bibliotecaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bibliotecaapp.data.model.Libro
import com.example.bibliotecaapp.viewmodel.LibroViewModel


@Composable
fun AgregarLibroScreen(
    viewModel: LibroViewModel = viewModel(),
    regresar: () -> Unit
) {


    var titulo by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }
    var editorial by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }


    var errorTitulo by remember { mutableStateOf("") }
    var errorAutor by remember { mutableStateOf("") }
    var errorEditorial by remember { mutableStateOf("") }
    var errorAnio by remember { mutableStateOf("") }


    val cargando by viewModel.cargando.collectAsState()
    val errorServidor by viewModel.error.collectAsState()
    val exito by viewModel.exito.collectAsState()



    // Regresar solamente si Flask respondió correctamente

    LaunchedEffect(exito){

        if(exito){

            viewModel.limpiarMensaje()
            regresar()

        }

    }



    Column(

        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.Center

    ){



        Card(

            modifier = Modifier.fillMaxWidth(),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )

        ){



            Column(

                modifier = Modifier
                    .padding(20.dp)

            ){



                Text(

                    text = "Agregar nuevo libro",

                    style = MaterialTheme.typography.headlineSmall,

                    fontWeight = FontWeight.Bold

                )



                Spacer(
                    modifier = Modifier.height(20.dp)
                )




                if(cargando){

                    CircularProgressIndicator()

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                }



                errorServidor?.let {


                    Text(

                        text = it,

                        color = Color.Red

                    )


                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                }




                CampoLibro(

                    valor = titulo,

                    cambio = {

                        titulo = it

                        errorTitulo = validarTexto(
                            it,
                            "El título"
                        )

                    },

                    etiqueta = "Título",

                    error = errorTitulo

                )



                Spacer(
                    modifier = Modifier.height(10.dp)
                )




                CampoLibro(

                    valor = autor,

                    cambio = {

                        autor = it

                        errorAutor = validarTexto(
                            it,
                            "El autor"
                        )

                    },

                    etiqueta = "Autor",

                    error = errorAutor

                )



                Spacer(
                    modifier = Modifier.height(10.dp)
                )




                CampoLibro(

                    valor = editorial,

                    cambio = {

                        editorial = it

                        errorEditorial = validarTexto(
                            it,
                            "La editorial"
                        )

                    },

                    etiqueta = "Editorial",

                    error = errorEditorial

                )




                Spacer(
                    modifier = Modifier.height(10.dp)
                )




                OutlinedTextField(

                    value = anio,

                    onValueChange = {


                        if(it.all { c -> c.isDigit() }){


                            anio = it


                            errorAnio = validarAnio(it)

                        }


                    },


                    label = {

                        Text("Año")

                    },


                    modifier = Modifier.fillMaxWidth(),


                    isError = errorAnio.isNotEmpty()

                )



                if(errorAnio.isNotEmpty()){

                    Text(

                        text = errorAnio,

                        color = Color.Red

                    )

                }




                Spacer(
                    modifier = Modifier.height(20.dp)
                )





                Button(

                    enabled = !cargando,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),


                    onClick = {



                        errorTitulo =
                            validarTexto(
                                titulo,
                                "El título"
                            )


                        errorAutor =
                            validarTexto(
                                autor,
                                "El autor"
                            )


                        errorEditorial =
                            validarTexto(
                                editorial,
                                "La editorial"
                            )


                        errorAnio =
                            validarAnio(anio)



                        if(

                            errorTitulo.isEmpty() &&
                            errorAutor.isEmpty() &&
                            errorEditorial.isEmpty() &&
                            errorAnio.isEmpty()

                        ){


                            val libro = Libro(

                                titulo = titulo,

                                autor = autor,

                                editorial = editorial,

                                anio = anio.toInt()

                            )


                            viewModel.agregarLibro(libro)


                        }



                    }

                ){


                    Text(
                        text = "Guardar libro"
                    )


                }


            }

        }

    }

}




@Composable
fun CampoLibro(

    valor:String,

    cambio:(String)->Unit,

    etiqueta:String,

    error:String

){


    Column {


        OutlinedTextField(

            value = valor,

            onValueChange = cambio,

            label = {

                Text(etiqueta)

            },

            modifier = Modifier.fillMaxWidth(),

            isError = error.isNotEmpty()

        )



        if(error.isNotEmpty()){

            Text(

                text = error,

                color = Color.Red

            )

        }


    }


}




fun validarTexto(

    texto:String,

    campo:String

):String{


    return when{


        texto.isBlank() ->

            "$campo es obligatorio"



        texto.length < 3 ->

            "$campo debe tener mínimo 3 caracteres"



        else -> ""

    }


}




fun validarAnio(

    anio:String

):String{


    return when{


        anio.isBlank() ->

            "El año es obligatorio"



        anio.toIntOrNull()==null ->

            "El año debe ser numérico"



        anio.toInt()<1000 ->

            "Año inválido"



        anio.toInt()>2026 ->

            "El año no puede superar 2026"



        else -> ""

    }


}