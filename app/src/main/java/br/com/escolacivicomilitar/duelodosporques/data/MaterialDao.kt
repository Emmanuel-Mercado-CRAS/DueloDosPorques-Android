package br.com.escolacivicomilitar.duelodosporques.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MaterialDao {

    @Insert
    suspend fun insert(material: MaterialEstudo): Long

    @Delete
    suspend fun delete(material: MaterialEstudo)

    /** A lista se atualiza sozinha na tela sempre que o banco muda. */
    @Query("SELECT * FROM materiais ORDER BY dataCriacao DESC")
    fun listarTodos(): Flow<List<MaterialEstudo>>
}
