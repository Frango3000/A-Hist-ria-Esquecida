# Minecraft: A História Esquecida

Mod narrativo de exploração arqueológica para Minecraft Java 1.20.2 + Forge 48.1.0.

## Instalação para teste
1. Instale Minecraft Forge 1.20.2 (48.1.0).
2. Coloque o JAR do mod e GeckoLib Forge 1.20.2 (4.3.1) na pasta `.minecraft/mods`.
3. Inicie o perfil Forge e entre em um mundo.
4. Na primeira entrada, o jogador recebe automaticamente o Guia de Campo.
5. Use o Guia de Campo para ler as instruções iniciais.
6. No Criativo, procure a aba própria **A História Esquecida**. Os itens também aparecem nas abas Ferramentas e Utilidades e Blocos de Construção.

## Conteúdo implementado
- Guia de Campo entregue automaticamente uma vez por jogador.
- Aba criativa própria com todos os itens e blocos do mod.
- Atalhos de acesso nas abas criativas padrão.
- Fragmento de Inscrição, Diário de Campo, Cristal de Memória, Pedra de Fundação Antiga e Pedestal de Memória.
- Registros e missões com progresso persistente por jogador.
- Primeira ruína arqueológica de superfície gerada raramente no Overworld.

## Estado do projeto
Versão 0.1.1 — correção de onboarding e acesso aos itens. Compilação automatizada e teste de inicialização ainda pendentes.

## Compilar
Java 17 e Gradle 8.4: `gradle build --no-daemon`. O GitHub Actions publica o JAR após cada build aprovado.
