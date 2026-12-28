# Minecraft: A História Esquecida

Mod narrativo de exploração arqueológica para Minecraft Java 1.20.2 + Forge 48.1.0.

## Instalação para teste
1. Instale Minecraft Forge 1.20.2 (48.1.0).
2. Coloque o JAR do mod e GeckoLib Forge 1.20.2 (4.3.1) na pasta `.minecraft/mods`.
3. Inicie o perfil Forge e crie um mundo novo para testar a geração natural das ruínas.
4. Explore o Overworld para encontrar ruínas arqueológicas; o baú contém os itens iniciais.
5. No modo Criativo, use `/historia ajuda` para ver os comandos de teste.
6. Use `/historia itens` para receber os itens e blocos do mod.
7. Use `/historia ruina` para gerar uma ruína de teste perto de você.
8. O Diário de Campo é fabricado com livro, papel, pena e bússola. A receita vanilla de Livro e Pena permanece inalterada.

## Conteúdo implementado
- Aba criativa exclusiva “A História Esquecida”, com todos os itens e blocos do mod.
- Comandos de teste disponíveis somente no modo Criativo.
- Ruína arqueológica de superfície gerada no Overworld, com baú e tabela de saque própria.
- Guia de Campo e Fragmento de Inscrição obtidos por exploração.
- Diário de Campo com receita própria e distinta da receita vanilla.
- Cristal de Memória, Pedra de Fundação Antiga e Pedestal de Memória.
- Registros e missões com progresso persistente por jogador.

## Comandos de teste (modo Criativo)
- `/historia` ou `/historia ajuda` — mostra os comandos disponíveis.
- `/historia itens` — entrega os itens e blocos do mod.
- `/historia ruina` — gera uma ruína de teste à sua frente.

Os comandos existem para facilitar a validação dos conteúdos. A progressão normal continua baseada em exploração e obtenção natural.

## Estado do projeto
Versão 0.1.4 — correção do registro de comandos e posicionamento explícito da aba criativa. A compilação automática verifica o JAR gerado; os testes dentro do cliente Minecraft ainda precisam ser validados.

## Compilar
Java 17 e Gradle 8.4: `gradle build --no-daemon`.
