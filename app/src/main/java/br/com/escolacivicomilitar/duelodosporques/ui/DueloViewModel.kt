package br.com.escolacivicomilitar.duelodosporques.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import br.com.escolacivicomilitar.duelodosporques.data.AppDatabase
import br.com.escolacivicomilitar.duelodosporques.data.DueloRepository
import br.com.escolacivicomilitar.duelodosporques.data.MaterialEstudo
import br.com.escolacivicomilitar.duelodosporques.data.Partida
import br.com.escolacivicomilitar.duelodosporques.data.RESULTADO_DERROTA
import br.com.escolacivicomilitar.duelodosporques.data.RESULTADO_VITORIA
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Validação do título (Tela 2).
 * Devolve a mensagem de erro, ou null quando o título está certo.
 */
fun validarTitulo(titulo: String): String? {
    val limpo = titulo.trim()
    return when {
        limpo.isEmpty() -> "O título é obrigatório."
        limpo.length < 3 -> "O título deve ter pelo menos 3 caracteres."
        else -> null
    }
}

class DueloViewModel(application: Application) : AndroidViewModel(application) {

    private val repositorio = DueloRepository.from(AppDatabase.getInstance(application))

    // Dados que as telas observam. Mudou no banco, a tela atualiza sozinha.
    val materiais: StateFlow<List<MaterialEstudo>> = repositorio.materiais
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val vitorias: StateFlow<Int> = repositorio.vitorias
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    val derrotas: StateFlow<Int> = repositorio.derrotas
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0)

    fun salvarMaterial(titulo: String, tipo: String, status: String) {
        viewModelScope.launch {
            repositorio.salvarMaterial(
                MaterialEstudo(titulo = titulo.trim(), tipo = tipo, status = status)
            )
        }
    }

    fun excluirMaterial(material: MaterialEstudo) {
        viewModelScope.launch { repositorio.excluirMaterial(material) }
    }

    fun registrarPartida(venceu: Boolean, acertos: Int, erros: Int) {
        viewModelScope.launch {
            repositorio.registrarPartida(
                Partida(
                    resultado = if (venceu) RESULTADO_VITORIA else RESULTADO_DERROTA,
                    acertos = acertos,
                    erros = erros
                )
            )
        }
    }
}
