# Minecraft: A História Esquecida

Mod narrativo de exploração arqueológica para Minecraft Java 1.20.2 + Forge 48.1.0.

## Requisitos
- Java 17 (64 bits)
- Minecraft Forge MDK 1.20.2 - 48.1.0
- Gradle 8.4
- GeckoLib 4.3.1 para Forge 1.20.2 (baixada automaticamente pelo Gradle)

## Compilar
Com Gradle 8.4 instalado:
`gradle build --no-daemon`

O JAR será gerado em `build/libs/`. O GitHub Actions também compila automaticamente a cada atualização na branch `main` e publica o JAR como artefato da execução.

## Estado
Versão 0.1.0 — base do mod e primeiro item narrativo em desenvolvimento. A compilação automática está sendo validada após a integração da GeckoLib. O teste dentro do Minecraft ainda precisa ser realizado.

## Primeiro conteúdo
- Item Fragmento de Inscrição (pilha máxima 16).
- Ao usar o item, o jogador lê o primeiro registro narrativo.

## Bibliotecas
- [GeckoLib](https://github.com/bernie-g/geckolib) — motor de animação 3D. Dependência Forge 1.20.2, versão 4.3.1.
