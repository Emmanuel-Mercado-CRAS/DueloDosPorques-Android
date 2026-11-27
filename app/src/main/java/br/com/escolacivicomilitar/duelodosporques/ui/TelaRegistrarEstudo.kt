package br.com.escolacivicomilitar.duelodosporques.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val TIPOS = listOf("Aula", "PDF", "Vídeo")
private val STATUS = listOf("Estudado", "Pendente")

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun TelaRegistrarEstudo(viewModel: DueloViewModel, onVoltar: () -> Unit) {
    // O que o usuário digitou e escolheu. rememberSaveable guarda mesmo se girar a tela.
    var titulo by rememberSaveable { mutableStateOf("") }
    var tipo by rememberSaveable { mutableStateOf("Aula") }
    var status by rememberSaveable { mutableStateOf("Pendente") }
    var mensagemErro by rememberSaveable { mutableStateOf<String?>(null) }
    val contexto = LocalContext.current

    fun salvar() {
        val erro = validarTitulo(titulo)
        if (erro != null) {
            mensagemErro = erro          // mostra o erro e NÃO salva
        } else {
            viewModel.salvarMaterial(titulo, tipo, status)
            Toast.makeText(contexto, "Material salvo!", Toast.LENGTH_SHORT).show()
            onVoltar()                   // volta para a Tela 1
        }
    }

    Scaffold(
        topBar = {
            BarraSuperior(
                titulo = "Registrar Estudo",
                subtitulo = "Novo material de estudo",
                onVoltar = onVoltar
            )
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(onClick = onVoltar, modifier = Modifier.weight(1f)) {
                    Text("Cancelar")
                }
                Button(
                    onClick = { salvar() },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Dourado,
                        contentColor = AzulMarinho
                    )
                ) {
                    Text("Salvar", fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { espaco ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(espaco)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            OutlinedTextField(
                value = titulo,
                onValueChange = {
                    titulo = it
                    mensagemErro = null      // some o erro quando a pessoa volta a digitar
                },
                label = { Text("Título do material *") },
                placeholder = { Text("Ex.: Por quê no fim da frase") },
                isError = mensagemErro != null,
                supportingText = {
                    Text(mensagemErro ?: "Obrigatório · mínimo de 3 caracteres")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Tipo de material", fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TIPOS.forEach { opcao ->
                        FilterChip(
                            selected = tipo == opcao,
                            onClick = { tipo = opcao },
                            label = { Text(opcao) }
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Status", fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    STATUS.forEach { opcao ->
                        FilterChip(
                            selected = status == opcao,
                            onClick = { status = opcao },
                            label = { Text(opcao) }
                        )
                    }
                }
            }
        }
    }
}
