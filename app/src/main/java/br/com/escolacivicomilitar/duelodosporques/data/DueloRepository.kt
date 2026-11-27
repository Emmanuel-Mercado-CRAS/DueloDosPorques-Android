package br.com.escolacivicomilitar.duelodosporques.data

import kotlinx.coroutines.flow.Flow

/** Ponto único de acesso aos dados: o ViewModel conversa só com o repositório. */
class DueloRepository(
    private val materialDao: MaterialDao,
    private val partidaDao: PartidaDao
) {
    val materiais: Flow<List<MaterialEstudo>> = materialDao.listarTodos()
    val vitorias: Flow<Int> = partidaDao.contarVitorias()
    val derrotas: Flow<Int> = partidaDao.contarDerrotas()

    suspend fun salvarMaterial(material: MaterialEstudo) = materialDao.insert(material)
    suspend fun excluirMaterial(material: MaterialEstudo) = materialDao.delete(material)
    suspend fun registrarPartida(partida: Partida) = partidaDao.insert(partida)

    companion object {
        fun from(db: AppDatabase) = DueloRepository(db.materialDao(), db.partidaDao())
    }
}
