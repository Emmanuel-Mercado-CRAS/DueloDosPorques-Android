package br.com.escolacivicomilitar.duelodosporques.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

/** Nomes das rotas (cada rota é uma tela). */
object Rotas {
    const val ESTUDOS = "estudos"
    const val REGISTRAR = "registrar"
    const val DUELO = "duelo"
}

@Composable
fun AppDuelo() {
    val navController = rememberNavController()
    // Um único ViewModel, compartilhado pelas três telas.
    val dueloViewModel: DueloViewModel = viewModel()

    NavHost(navController = navController, startDestination = Rotas.ESTUDOS) {

        composable(Rotas.ESTUDOS) {
            TelaMeusEstudos(
                viewModel = dueloViewModel,
                onRegistrar = { navController.navigate(Rotas.REGISTRAR) },
                onDuelo = { navController.navigate(Rotas.DUELO) }
            )
        }

        composable(Rotas.REGISTRAR) {
            TelaRegistrarEstudo(
                viewModel = dueloViewModel,
                onVoltar = { navController.popBackStack() }
            )
        }

        composable(Rotas.DUELO) {
            TelaDuelo(
                viewModel = dueloViewModel,
                onVoltar = { navController.popBackStack() }
            )
        }
    }
}
