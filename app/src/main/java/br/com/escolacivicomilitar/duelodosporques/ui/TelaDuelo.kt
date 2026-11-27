package br.com.escolacivicomilitar.duelodosporques.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.escolacivicomilitar.duelodosporques.data.bancoDePerguntas

private const val HP_MAXIMO = 100
private const val DANO_POR_GOLPE = 10

@Composable
fun TelaDuelo(viewModel: DueloViewModel, onVoltar: () -> Unit) {
    // Estado do duelo (tudo o que muda durante a partida)
    var perguntas by remember { mutableStateOf(bancoDePerguntas.shuffled()) }
    var rodada by remember { mutableIntStateOf(0) }
    var hpJogador by remember { mutableIntStateOf(HP_MAXIMO) }
    var hpInimigo by remember { mutableIntStateOf(HP_MAXIMO) }
    var acertos by remember { mutableIntStateOf(0) }
    var erros by remember { mutableIntStateOf(0) }
    var escolha by remember { mutableStateOf<Int?>(null) }   // null = ainda não respondeu
    var terminou by remember { mutableStateOf(false) }

    if (terminou) {
        TelaResultado(
            venceu = hpInimigo == 0,
            acertos = acertos,
            erros = erros,
            hpJogador = hpJogador,
            hpInimigo = hpInimigo,
            onJogarNovamente = {
                perguntas = bancoDePerguntas.shuffled()
                rodada = 0
                hpJogador = HP_MAXIMO
                hpInimigo = HP_MAXIMO
                acertos = 0
                erros = 0
                escolha = null
                terminou = false
            },
            onVoltar = onVoltar
        )
        return
    }

    // Se as perguntas acabarem antes do fim, elas recomeçam do início (%).
    val pergunta = perguntas[rodada % perguntas.size]
    val respondeu = escolha != null
    val acertou = escolha == pergunta.correta
    val dueloAcabou = hpJogador == 0 || hpInimigo == 0

    fun responder(indice: Int) {
        if (respondeu) return
        escolha = indice
        if (indice == pergunta.correta) {
            acertos++
            hpInimigo = (hpInimigo - DANO_POR_GOLPE).coerceAtLeast(0)   // você ataca
        } else {
            erros++
            hpJogador = (hpJogador - DANO_POR_GOLPE).coerceAtLeast(0)   // o inimigo ataca
        }
    }

    fun avancar() {
        if (dueloAcabou) {
            viewModel.registrarPartida(venceu = hpInimigo == 0, acertos = acertos, erros = erros)
            terminou = true
        } else {
            rodada++
            escolha = null
        }
    }

    Scaffold(
        topBar = {
            BarraSuperior(titulo = "Duelo dos Porquês", subtitulo = "Acerte para atacar!", onVoltar = onVoltar)
        },
        bottomBar = {
            if (respondeu) {
                Box(
                    Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp)
                ) {
                    Button(
                        onClick = { avancar() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Dourado,
                            contentColor = AzulMarinho
                        )
                    ) {
                        Text(
                            if (dueloAcabou) "Ver resultado" else "Próxima pergunta",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    ) { espaco ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(espaco)
                .verticalScroll(rememberScrollState())
        ) {
            PainelDeHp(hpJogador = hpJogador, hpInimigo = hpInimigo)

            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Pergunta ${rodada + 1}", color = Color.Gray)
                    Spacer(Modifier.weight(1f))
                    Text("Acertos $acertos · Erros $erros", fontWeight = FontWeight.SemiBold)
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("COMPLETE A FRASE", color = Ambar, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text(
                            pergunta.enunciado,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                pergunta.alternativas.forEachIndexed { indice, alternativa ->
                    val corDeFundo = when {
                        !respondeu -> Color.White
                        indice == pergunta.correta -> VerdeClaro
                        indice == escolha -> VermelhoClaro
                        else -> Color.White
                    }
                    OutlinedButton(
                        onClick = { responder(indice) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = corDeFundo,
                            contentColor = AzulMarinho
                        )
                    ) {
                        Text(
                            "${'A' + indice})   $alternativa",
                            modifier = Modifier.fillMaxWidth(),
                            fontSize = 16.sp
                        )
                    }
                }

                if (respondeu) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (acertou) VerdeClaro else VermelhoClaro
                        )
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                if (acertou) "Acertou! O inimigo perdeu $DANO_POR_GOLPE HP."
                                else "Errou! Você perdeu $DANO_POR_GOLPE HP. A certa é “${pergunta.alternativas[pergunta.correta]}”.",
                                color = if (acertou) VerdeAcerto else VermelhoErro,
                                fontWeight = FontWeight.Bold
                            )
                            Text(pergunta.explicacao, fontSize = 14.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PainelDeHp(hpJogador: Int, hpInimigo: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AzulMedio)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        BarraDeHp("VOCÊ", hpJogador, Color(0xFF4CC47E), Modifier.weight(1f))
        Text("VS", color = Dourado, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
        BarraDeHp("INIMIGO DOS PORQUÊS", hpInimigo, Color(0xFFF26B6B), Modifier.weight(1f))
    }
}

@Composable
private fun BarraDeHp(nome: String, hp: Int, cor: Color, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(nome, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp, maxLines = 1)
        LinearProgressIndicator(
            progress = { hp / HP_MAXIMO.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp),
            color = cor,
            trackColor = Color.White.copy(alpha = 0.2f)
        )
        Text("$hp / $HP_MAXIMO HP", color = TextoSuave, fontSize = 12.sp)
    }
}

@Composable
private fun TelaResultado(
    venceu: Boolean,
    acertos: Int,
    erros: Int,
    hpJogador: Int,
    hpInimigo: Int,
    onJogarNovamente: () -> Unit,
    onVoltar: () -> Unit
) {
    Scaffold(containerColor = AzulMarinho) { espaco ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(espaco)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                if (venceu) "VITÓRIA!" else "DERROTA",
                color = if (venceu) Dourado else Color(0xFFF26B6B),
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                if (venceu) "Você derrotou o Inimigo dos Porquês!"
                else "O Inimigo dos Porquês venceu desta vez.",
                color = Color.White,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(24.dp))
            Row(Modifier.fillMaxWidth()) {
                Estatistica("Acertos", acertos, Modifier.weight(1f))
                Estatistica("Erros", erros, Modifier.weight(1f))
                if (venceu) {
                    Estatistica("Seu HP", hpJogador, Modifier.weight(1f))
                } else {
                    Estatistica("HP inimigo", hpInimigo, Modifier.weight(1f))
                }
            }
            Spacer(Modifier.height(16.dp))
            Text(
                if (venceu) "Partida salva no placar (+1 vitória)."
                else "Partida salva no placar (+1 derrota). Revise o material e tente de novo!",
                color = TextoSuave,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(32.dp))
            Button(
                onClick = onJogarNovamente,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Dourado, contentColor = AzulMarinho)
            ) {
                Text("Jogar novamente", fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(10.dp))
            OutlinedButton(
                onClick = onVoltar,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
            ) {
                Text("Voltar aos estudos")
            }
        }
    }
}

@Composable
private fun Estatistica(rotulo: String, valor: Int, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text("$valor", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
        Text(rotulo, color = TextoSuave, fontSize = 12.sp)
    }
}
