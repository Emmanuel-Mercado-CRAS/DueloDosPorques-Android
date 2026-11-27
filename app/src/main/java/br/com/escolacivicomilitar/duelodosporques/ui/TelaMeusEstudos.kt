package br.com.escolacivicomilitar.duelodosporques.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.escolacivicomilitar.duelodosporques.data.MaterialEstudo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun TelaMeusEstudos(
    viewModel: DueloViewModel,
    onRegistrar: () -> Unit,
    onDuelo: () -> Unit
) {
    // Lendo do banco: quando o banco muda, estas variáveis mudam e a tela redesenha.
    val materiais by viewModel.materiais.collectAsState()
    val vitorias by viewModel.vitorias.collectAsState()
    val derrotas by viewModel.derrotas.collectAsState()

    Scaffold(
        topBar = { BarraSuperior(titulo = "Meus Estudos", subtitulo = "Duelo dos Porquês") },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(onClick = onRegistrar, modifier = Modifier.fillMaxWidth()) {
                    Text("+ Registrar estudo")
                }
                Button(
                    onClick = onDuelo,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Dourado,
                        contentColor = AzulMarinho
                    )
                ) {
                    Text("Entrar no duelo", fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { espaco ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(espaco),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { Placar(vitorias = vitorias, derrotas = derrotas) }
            item {
                Text(
                    "Meus materiais (${materiais.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            if (materiais.isEmpty()) {
                item {
                    Text(
                        "Nenhum material ainda. Toque em \"Registrar estudo\" para começar.",
                        color = Color.Gray
                    )
                }
            }
            items(materiais, key = { it.id }) { material ->
                CardMaterial(
                    material = material,
                    onExcluir = { viewModel.excluirMaterial(material) }
                )
            }
        }
    }
}

@Composable
private fun Placar(vitorias: Int, derrotas: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        CaixaDoPlacar("VITÓRIAS", vitorias, VerdeAcerto, VerdeClaro, Modifier.weight(1f))
        CaixaDoPlacar("DERROTAS", derrotas, VermelhoErro, VermelhoClaro, Modifier.weight(1f))
    }
}

@Composable
private fun CaixaDoPlacar(
    rotulo: String,
    valor: Int,
    corTexto: Color,
    corFundo: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = corFundo)
    ) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
            Text(rotulo, color = corTexto, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text("$valor", color = corTexto, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun CardMaterial(material: MaterialEstudo, onExcluir: () -> Unit) {
    val formatoData = SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("pt-BR"))
    val estudado = material.status == "Estudado"

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(start = 14.dp, top = 12.dp, end = 6.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(material.titulo, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                Text(
                    "${material.tipo} · ${formatoData.format(Date(material.dataCriacao))}",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Surface(
                    color = if (estudado) VerdeClaro else AmareloClaro,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        material.status,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        color = if (estudado) VerdeAcerto else Ambar,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                TextButton(onClick = onExcluir) {
                    Text("Excluir", color = VermelhoErro, fontSize = 12.sp)
                }
            }
        }
    }
}
