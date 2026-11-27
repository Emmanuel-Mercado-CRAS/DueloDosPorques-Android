package br.com.escolacivicomilitar.duelodosporques.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Cores do wireframe (Figura 1 do relatório)
val AzulMarinho = Color(0xFF14213D)
val AzulMedio = Color(0xFF1F3A68)
val Dourado = Color(0xFFFCA311)
val FundoClaro = Color(0xFFF4F6FA)
val TextoSuave = Color(0xFFAFC0DA)
val VerdeAcerto = Color(0xFF2E9E5B)
val VerdeClaro = Color(0xFFE3F5EA)
val VermelhoErro = Color(0xFFD64545)
val VermelhoClaro = Color(0xFFFDE8E8)
val Ambar = Color(0xFFB7791F)
val AmareloClaro = Color(0xFFFFF3DC)

private val esquemaDeCores = lightColorScheme(
    primary = AzulMarinho,
    onPrimary = Color.White,
    secondary = Dourado,
    onSecondary = AzulMarinho,
    background = FundoClaro,
    surface = Color.White,
    error = VermelhoErro
)

/** Tema do app: aplica as cores acima em todas as telas. */
@Composable
fun TemaDuelo(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = esquemaDeCores, content = content)
}

/** Barra azul do topo. Se receber onVoltar, mostra a seta de voltar. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(titulo: String, subtitulo: String? = null, onVoltar: (() -> Unit)? = null) {
    TopAppBar(
        title = {
            Column {
                Text(titulo, fontWeight = FontWeight.Bold)
                if (subtitulo != null) {
                    Text(subtitulo, color = Dourado, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        navigationIcon = {
            if (onVoltar != null) {
                IconButton(onClick = onVoltar) { Text("←", fontSize = 24.sp) }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AzulMarinho,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White
        )
    )
}
