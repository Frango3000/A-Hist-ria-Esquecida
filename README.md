# Minecraft: A História Esquecida

Mod narrativo de exploração arqueológica para Minecraft Java 1.20.2 + Forge 48.1.0.

## Instalação para teste
1. Instale Minecraft Forge 1.20.2 (48.1.0).
2. Coloque o JAR do mod e GeckoLib Forge 1.20.2 (4.3.1) na pasta `.minecraft/mods`.
3. Inicie o perfil Forge e crie um mundo novo para testar a geração das ruínas.
4. Explore o Overworld para encontrar as ruínas arqueológicas. Cada ruína contém um baú com itens de início da campanha.
5. O Guia de Campo e o Fragmento de Inscrição são encontrados no baú da ruína.
6. O Diário de Campo é fabricado com livro, pena e tinta.
7. O Cristal de Memória é fabricado com fragmentos de ametista e um fragmento de eco, obtido naturalmente em Cidades Antigas.
8. A Pedra de Fundação Antiga e o Pedestal de Memória também possuem receitas de fabricação.

## Conteúdo implementado
- Ruína arqueológica de superfície gerada no Overworld, com baú e tabela de saque própria.
- Guia de Campo e Fragmento de Inscrição obtidos por exploração, sem entrega automática.
- Diário de Campo e Cristal de Memória fabricáveis com materiais do jogo.
- Pedra de Fundação Antiga e Pedestal de Memória fabricáveis.
- Registros e missões com progresso persistente por jogador.
- Cristal de Memória ativa o Pedestal e libera uma nova descoberta.

## Estado do projeto
Versão 0.1.2 — progressão natural de obtenção de itens e saque da primeira ruína. A compilação e o teste automatizado de inicialização são executados pelo GitHub Actions.

## Compilar
Java 17 e Gradle 8.4: `gradle build --no-daemon`. O GitHub Actions publica o JAR após cada build aprovado.
