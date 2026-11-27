package br.com.escolacivicomilitar.duelodosporques.data

/** Uma pergunta do duelo. `correta` é a posição da resposta certa (começa em 0). */
data class Pergunta(
    val enunciado: String,
    val alternativas: List<String>,
    val correta: Int,
    val explicacao: String
)

/** As quatro formas, sempre na mesma ordem: 0, 1, 2, 3. */
private val FORMAS = listOf("por que", "por quê", "porque", "porquê")

private const val POR_QUE = 0
private const val POR_QUE_ACENTO = 1
private const val PORQUE = 2
private const val PORQUE_SUBSTANTIVO = 3

val bancoDePerguntas: List<Pergunta> = listOf(
    Pergunta(
        "______ você não veio ontem?", FORMAS, POR_QUE,
        "No início de uma pergunta direta, usa-se “por que”: separado e sem acento."
    ),
    Pergunta(
        "Você chorou ______?", FORMAS, POR_QUE_ACENTO,
        "No fim da pergunta, antes do ponto de interrogação, usa-se “por quê”: separado e com acento."
    ),
    Pergunta(
        "Faltei ______ estava com febre.", FORMAS, PORQUE,
        "Aqui a palavra explica a causa (dá para trocar por “pois”). Usa-se “porque”: junto e sem acento."
    ),
    Pergunta(
        "Não entendi o ______ da sua bronca.", FORMAS, PORQUE_SUBSTANTIVO,
        "Com o artigo “o” antes, a palavra vira substantivo e significa “o motivo”. Usa-se “porquê”."
    ),
    Pergunta(
        "Gostaria de saber ______ você se atrasou.", FORMAS, POR_QUE,
        "Pergunta indireta, no meio da frase (= por qual motivo). Usa-se “por que”."
    ),
    Pergunta(
        "Estude ______ conhecimento é poder!", FORMAS, PORQUE,
        "É uma explicação (= pois). Usa-se “porque”."
    ),
    Pergunta(
        "Andar a pé, ______?", FORMAS, POR_QUE_ACENTO,
        "Fim de frase interrogativa, antes da pontuação. Usa-se “por quê”."
    ),
    Pergunta(
        "O caminho ______ passei é muito bonito.", FORMAS, POR_QUE,
        "Dá para trocar por “pelo qual”. Usa-se “por que”."
    ),
    Pergunta(
        "Ninguém entendeu o ______ da confusão.", FORMAS, PORQUE_SUBSTANTIVO,
        "Precedido de artigo, significa “a razão”. Usa-se “porquê”."
    ),
    Pergunta(
        "Ele saiu e eu não sei ______.", FORMAS, POR_QUE_ACENTO,
        "No fim da frase, seguido de ponto final. Usa-se “por quê”."
    ),
    Pergunta(
        "Levei o casaco ______ estava frio.", FORMAS, PORQUE,
        "Indica a causa (= já que). Usa-se “porque”."
    ),
    Pergunta(
        "A razão ______ ele agiu assim, eu não sei.", FORMAS, POR_QUE,
        "Dá para trocar por “pela qual”. Usa-se “por que”."
    )
)
