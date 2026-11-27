package br.com.escolacivicomilitar.duelodosporques.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PartidaDao {

    @Insert
    suspend fun insert(partida: Partida): Long

    @Query("SELECT COUNT(*) FROM partidas WHERE resultado = 'VITORIA'")
    fun contarVitorias(): Flow<Int>

    @Query("SELECT COUNT(*) FROM partidas WHERE resultado = 'DERROTA'")
    fun contarDerrotas(): Flow<Int>
}
