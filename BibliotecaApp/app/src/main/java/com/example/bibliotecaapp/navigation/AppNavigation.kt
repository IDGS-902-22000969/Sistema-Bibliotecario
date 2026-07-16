package com.example.bibliotecaapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bibliotecaapp.ui.screens.AgregarLibroScreen
import com.example.bibliotecaapp.ui.screens.EditarLibroScreen
import com.example.bibliotecaapp.ui.screens.ListaLibrosScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {

        composable("lista") {

            ListaLibrosScreen(

                irAgregar = {
                    navController.navigate("agregar")
                },

                irEditar = { id ->
                    navController.navigate("editar/$id")
                }

            )

        }

        composable("agregar") {

            AgregarLibroScreen(
                regresar = {
                    navController.popBackStack()
                }
            )

        }

        composable(
            route = "editar/{id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("id") ?: 0

            EditarLibroScreen(
                id = id,
                regresar = {
                    navController.popBackStack()
                }
            )

        }

    }

}