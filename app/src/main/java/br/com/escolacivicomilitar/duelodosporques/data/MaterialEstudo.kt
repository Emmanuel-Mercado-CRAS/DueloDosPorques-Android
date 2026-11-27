package br.com.escolacivicomilitar.duelodosporques.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Material de estudo registrado pelo aluno (Tela 2) e listado na Tela 1. */
@Entity(tableName = "materiais")
data class MaterialEstudo(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val titulo: String,
    val tipo: String,      // "Aula", "PDF" ou "Vídeo"
    val status: String,    // "Estudado" ou "Pendente"
    val dataCriacao: Long = System.currentTimeMillis()
)
