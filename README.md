# Minecraft: A História Esquecida

Mod narrativo de exploração arqueológica para Minecraft Java 1.20.2 + Forge 48.1.0.

## Requisitos
- Java 17 (64 bits)
- Minecraft Forge 1.20.2 — 48.1.0
- Gradle 8.4
- GeckoLib 4.3.1 para Forge 1.20.2 (baixada automaticamente pelo Gradle)

## Compilar
Com Gradle 8.4 instalado:
`gradle build --no-daemon`

O JAR será gerado em `build/libs/`. O GitHub Actions compila automaticamente a cada atualização na branch `main` e publica o JAR como artefato da execução.

## Conteúdo implementado
- Fragmento de Inscrição: ao ser usado, registra a primeira descoberta e conclui a missão inicial.
- Diário de Campo: consulta registros e missões; pode ser fabricado.
- Catálogo persistente de registros e missões por jogador.
- Pedra de Fundação Antiga e Pedestal de Memória, com modelos, receitas e loot.
- Cristal de Memória: pode ser fabricado e ativa o pedestal para revelar o segundo registro.
- Primeira ruína arqueológica de superfície, gerada raramente no Overworld, com piso deteriorado, pilares, paredes quebradas, pedestal e Fragmento de Inscrição.

## Estado do projeto
Versão 0.1.0 — protótipo jogável em desenvolvimento. A base, os itens, o diário, o pedestal e a geração inicial da ruína já passaram por compilações automatizadas anteriores. A integração mais recente do fragmento na ruína está aguardando a execução #41.

**Importante:** a compilação automatizada não substitui o teste dentro do Minecraft. O teste manual de geração da ruína, coleta do fragmento, interação com o pedestal e persistência do progresso ainda precisa ser realizado.

## Bibliotecas
- [GeckoLib](https://github.com/bernie-g/geckolib) — motor de animação 3D. Dependência Forge 1.20.2, versão 4.3.1.
