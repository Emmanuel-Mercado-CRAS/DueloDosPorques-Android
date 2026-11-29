# Duelo dos Porquês — App Android

App educativo de Língua Portuguesa: o aluno registra o que estudou sobre o uso dos porquês e testa o conhecimento num duelo de perguntas contra o "Inimigo dos Porquês".

Versão Android do jogo web do site Escola Cívico-Militar:
https://emmanuel-mercado-cras.github.io/Escola-Civico-Militar/duelo-porques.html

Trabalho final da disciplina Fundamentos do Desenvolvimento Mobile — UNINTER.
Aluno: Wellington Emmanuel Caetano — RU 2176736 — Turma 2025/03.

## O que o app faz

- **Tela 1 — Meus Estudos:** placar de vitórias e derrotas e lista dos materiais estudados.
- **Tela 2 — Registrar Estudo:** cadastra um material (título, tipo e status), com validação do título (obrigatório, mínimo de 3 caracteres).
- **Tela 3 — Duelo:** 12 perguntas sobre por que / por quê / porque / porquê. Cada acerto tira 10 HP do inimigo e cada erro tira 10 HP do jogador. No fim, mostra Vitória ou Derrota e grava a partida.
- Os materiais e o placar ficam salvos no aparelho (Room/SQLite) e continuam lá depois de fechar o app.

## Tecnologias

- Kotlin
- Jetpack Compose (Material 3)
- Navigation Compose (3 rotas)
- ViewModel + StateFlow
- Room (SQLite) com KSP
- Android Gradle Plugin 9.5 — minSdk 24, targetSdk 37

## Como abrir no Android Studio

1. Instale o Android Studio (versão 2026.2 ou mais nova).
2. No GitHub, clique em **Code > Download ZIP** e descompacte. Ou clone: