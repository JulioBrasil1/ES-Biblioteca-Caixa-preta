# Fase 3 — Desenvolvimento Orientado a Testes (TDD)

## 1. Objetivo

Implementar a classe `FilaReservas` utilizando a metodologia TDD, respeitando as regras estabelecidas no enunciado do projeto.

O desenvolvimento foi realizado na branch `fase3-tdd`, preservando as implementações e os testes das fases anteriores.

## 2. Metodologia

O desenvolvimento seguiu o ciclo Red-Green-Refactor:

- **RED:** criação de testes antes da implementação da funcionalidade correspondente.
- **GREEN:** implementação do código necessário para aprovação dos testes.
- **REFACTOR:** melhoria da organização interna do código, preservando seu comportamento.

Os primeiros ciclos foram realizados individualmente. Posteriormente, regras relacionadas foram agrupadas em ciclos maiores para reduzir a quantidade de operações de versionamento.

Os testes complementares que já eram atendidos pela implementação existente não tiveram falhas provocadas artificialmente.

## 3. Planejamento dos testes

| Identificação | Regra | Cenário |
|---|---|---|
| TDD01 | R1 | Fila nova possui tamanho zero |
| TDD02 | R1 | Fila vazia retorna Optional.empty() |
| TDD03 | R2 | Reservar aluno aumenta o tamanho |
| TDD04 | R2 | Retornar aluno reservado |
| TDD05 | R2 | Remover usuário retornado |
| TDD06 | R2 | Ordem FIFO entre alunos |
| TDD07 | R3 | Prioridade dos professores |
| TDD08 | R3 | Ordem FIFO entre professores |
| TDD09 | R3 | Preservação da ordem das categorias |
| TDD10 | R4 | Rejeitar visitantes |
| TDD11 | R5 | Rejeitar usuário duplicado |
| TDD12 | R5 | Rejeitar duplicidade com tipo diferente |
| TDD13 | R6 | Aceitar cinco reservas |
| TDD14 | R6 | Rejeitar sexto aluno |
| TDD15 | R6 | Rejeitar sexto professor |
| TDD16 | R6 | Liberar espaço após remoção |
| TDD17 | R7 | Cancelar usuário existente |
| TDD18 | R7 | Reduzir tamanho após cancelamento |
| TDD19 | R7 | Cancelar usuário inexistente |
| TDD20 | R7 | Preservar ordem após cancelamento |
| TDD21 | R8 | Primeira posição igual a um |
| TDD22 | R8 | Usuário inexistente possui posição zero |
| TDD23 | R8 | Posições respeitam prioridade |
| TDD24 | R8 | Atualizar posições após remoções |
| TDD25 | Validação | Reservar usuário nulo |
| TDD26 | Validação | Reservar usuário vazio |
| TDD27 | Validação | Reservar usuário em branco |
| TDD28 | Validação | Reservar com tipo nulo |
| TDD29 | Validação | Cancelar usuário nulo |
| TDD30 | Validação | Cancelar usuário vazio |
| TDD31 | Validação | Cancelar usuário em branco |
| TDD32 | Validação | Consultar posição de usuário nulo |
| TDD33 | Validação | Consultar posição de usuário vazio |
| TDD34 | Validação | Consultar posição de usuário em branco |

## 4. Estrutura da implementação

A classe utiliza uma lista `ArrayList` para armazenar as reservas.

Cada reserva é representada por um record privado denominado `Reserva`, contendo o nome e o tipo do usuário.

Professores são inseridos após os professores que já estão na fila e antes dos alunos. Alunos são inseridos no final da lista. Dessa forma, a prioridade dos professores e a ordem de chegada dentro de cada categoria são preservadas.

A capacidade máxima é definida pela constante `CAPACIDADE_MAXIMA`, cujo valor é cinco.

### Métodos públicos

| Método | Responsabilidade |
|---|---|
| reservar | Validar e inserir uma reserva |
| tamanho | Retornar a quantidade de reservas |
| proximo | Remover e retornar o primeiro usuário |
| cancelar | Remover uma reserva específica |
| posicao | Consultar a posição de um usuário |

## 5. Refatoração

Após a implementação das funcionalidades, foram extraídos dois métodos privados:

- `validarUsuario`: centraliza a validação de nomes nulos, vazios ou em branco.
- `buscarIndice`: centraliza a busca por usuários na lista de reservas.

A refatoração eliminou duplicações de código sem modificar as regras de negócio.

Após essa etapa, os 34 testes da classe `FilaReservasTest` continuaram sendo aprovados.

## 6. Resultados finais

Data da execução: 28/11/2026.

Comando utilizado: `mvn clean test`.

| Classe de testes | Executados | Aprovados | Falhas |
|---|---:|---:|---:|
| ExemploTest | 1 | 1 | 0 |
| RegrasBibliotecaTest | 106 | 64 | 42 |
| RegrasBibliotecaCaixaBrancaTest | 23 | 11 | 12 |
| FilaReservasTest | 34 | 34 | 0 |
| Total | 164 | 110 | 54 |

Não foram registrados erros de execução ou testes ignorados.

As 54 falhas pertencem aos testes das fases anteriores e correspondem às manifestações dos defeitos identificados no código fornecido pelo professor.

A classe desenvolvida na fase 3 apresentou aprovação de 100% dos 34 testes implementados.

## 7. Arquivos desenvolvidos

- `src/main/java/br/edu/biblioteca/FilaReservas.java`
- `src/test/java/br/edu/biblioteca/FilaReservasTest.java`
- `TDD.md`

O histórico de desenvolvimento está registrado nos commits da branch `fase3-tdd`, incluindo as etapas RED, GREEN, testes complementares e refatoração.

## 8. Conclusão

A implementação da fila de reservas contempla as oito regras de negócio e as validações de entradas previstas no enunciado.

Os resultados dos testes locais demonstram que os comportamentos verificados foram preservados após a refatoração.

A validação pelos testes de aceitação do professor permanece sujeita à avaliação da entrega.