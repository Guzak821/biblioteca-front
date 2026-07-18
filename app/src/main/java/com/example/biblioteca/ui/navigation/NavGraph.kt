package com.example.biblioteca.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.biblioteca.ui.screens.FormularioLibroScreen
import com.example.biblioteca.ui.screens.ListaLibrosScreen
import com.example.biblioteca.ui.viewmodel.LibroViewModel

object Rutas {
    const val LISTA = "lista"
    const val FORMULARIO = "formulario"
}

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {

    val viewModel: LibroViewModel = viewModel()

    NavHost(navController = navController, startDestination = Rutas.LISTA) {

        composable(Rutas.LISTA) {
            ListaLibrosScreen(
                viewModel = viewModel,
                onAgregarClick = {
                    viewModel.seleccionarLibro(null)
                    navController.navigate(Rutas.FORMULARIO)
                },
                onEditarClick = { libro ->
                    viewModel.seleccionarLibro(libro)
                    navController.navigate(Rutas.FORMULARIO)
                }
            )
        }

        composable(Rutas.FORMULARIO) {
            FormularioLibroScreen(
                viewModel = viewModel,
                libroExistente = viewModel.libroSeleccionado.value,
                onGuardadoExitoso = { navController.popBackStack() },
                onCancelar = { navController.popBackStack() }
            )
        }
    }
}
