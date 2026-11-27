package br.com.escolacivicomilitar.duelodosporques.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Resultado de um duelo (Tela 3). Alimenta o placar da Tela 1. */
@Entity(tableName = "partidas")
data class Partida(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val resultado: String, // RESULTADO_VITORIA ou RESULTADO_DERROTA
    val acertos: Int,
    val erros: Int,
    val data: Long = System.currentTimeMillis()
)

const val RESULTADO_VITORIA = "VITORIA"
const val RESULTADO_DERROTA = "DERROTA"
