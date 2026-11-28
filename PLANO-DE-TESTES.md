# Plano de Testes — Sistema Biblioteca

## Fase 1 — Caixa-preta

### Método: prazoDias(TipoUsuario tipo)

**Técnica:** Partição de equivalência.

O método recebe um valor do enum `TipoUsuario`. Foram identificadas três classes válidas e uma classe inválida.

| Classe | Entrada | Resultado esperado | Teste |
|---|---|---|---|
| CE1 — Válida | ALUNO | 14 | alunoDeveTerPrazoDe14Dias |
| CE2 — Válida | PROFESSOR | 30 | professorDeveTerPrazoDe30Dias |
| CE3 — Válida | VISITANTE | 7 | visitanteDeveTerPrazoDe7Dias |
| CE4 — Inválida | null | IllegalArgumentException | tipoNuloDeveLancarExcecao |

**Análise de valor-limite:** Não aplicável à entrada, pois `TipoUsuario` é uma enumeração sem intervalo numérico.

**Resultado da execução:** Os quatro testes da classe `RegrasBibliotecaTest` foram executados. Três passaram e um falhou, revelando um defeito no prazo de visitantes.

## Método: dataDevolucao(LocalDate retirada, TipoUsuario tipo)

**Técnicas:** Partição de equivalência e análise de valores-limite, complementadas pela análise estrutural realizada na Fase 2.

### Classes de equivalência

| Classe | Descrição | Teste |
|---|---|---|
| CE1 — Válida | Retirada com usuário ALUNO | alunoDeveDevolverApos14Dias |
| CE2 — Válida | Retirada com usuário PROFESSOR | professorDeveDevolverApos30Dias |
| CE3 — Válida | Retirada com usuário VISITANTE | visitanteDeveDevolverApos7Dias |
| CE4 — Inválida | Data de retirada nula | retiradaNulaDeveLancarExcecao |
| CE5 — Inválida | Tipo de usuário nulo | tipoNuloEmDataDevolucaoDeveLancarExcecao |

### Análise de valores-limite

| Fronteira | Teste | Resultado esperado |
|---|---|---|
| Sábado, imediatamente antes do domingo | devolucaoNoSabadoDeveSerMantida | Data mantida |
| Domingo | devolucaoNoDomingoDeveIrParaSegunda | Adiada um dia |
| Segunda-feira, imediatamente após o domingo | devolucaoNaSegundaDeveSerMantida | Data mantida |

**Critério de aprovação:** A data calculada deve corresponder ao prazo definido para o tipo de usuário, com adiamento somente quando a devolução cair em domingo.

### Resultado histórico da Fase 1

Foram executados oito testes, dos quais seis passaram e dois falharam.

Durante a Fase 2, verificou-se que um dos testes com falha possuía um resultado esperado incorreto e que outros dois casos não representavam adequadamente os dias da semana indicados em seus nomes.

Os resultados históricos foram preservados, mas a evidência inconsistente não deve ser utilizada isoladamente para comprovar um defeito da implementação.

### Revisão dos casos de teste na Fase 2

A análise estrutural identificou que a implementação verifica o dia da retirada, em vez do dia da devolução.

Foram revisados três testes existentes e adicionado um caso complementar.

A utilização do tipo PROFESSOR permite diferenciar o dia da semana da retirada do dia da semana da devolução, pois seu prazo de 30 dias não corresponde a um número inteiro de semanas.

### Casos de teste após a revisão

| Teste | Tipo | Retirada | Esperado | Obtido | Resultado |
|---|---|---|---|---|---|
| alunoDeveDevolverApos14Dias | ALUNO | 02/11/2026 | 16/11/2026 | 16/11/2026 | Aprovado |
| professorDeveDevolverApos30Dias | PROFESSOR | 02/11/2026 | 02/12/2026 | 02/12/2026 | Aprovado |
| visitanteDeveDevolverApos7Dias | VISITANTE | 02/11/2026 | 09/11/2026 | 12/11/2026 | Falha |
| devolucaoNoSabadoDeveSerMantida | ALUNO | 31/10/2026 | 14/11/2026 | 14/11/2026 | Aprovado |
| devolucaoNoDomingoDeveIrParaSegunda | PROFESSOR | 02/10/2026 | 02/11/2026 | 01/11/2026 | Falha |
| devolucaoNaSegundaDeveSerMantida | ALUNO | 09/11/2026 | 23/11/2026 | 23/11/2026 | Aprovado |
| retiradaNoDomingoComDevolucaoNaTercaDeveManterData | PROFESSOR | 01/11/2026 | 01/12/2026 | 02/12/2026 | Falha |
| retiradaNulaDeveLancarExcecao | ALUNO | null | IllegalArgumentException | IllegalArgumentException | Aprovado |
| tipoNuloEmDataDevolucaoDeveLancarExcecao | null | 02/11/2026 | IllegalArgumentException | IllegalArgumentException | Aprovado |

### Resultado da execução após a revisão

**Data da execução:** 28/11/2026.

| Indicador | Quantidade |
|---|---:|
| Testes executados | 9 |
| Testes aprovados | 6 |
| Falhas | 3 |
| Erros de execução | 0 |
| Testes ignorados | 0 |

### Defeitos confirmados

- **Defeito 02:** Ajuste incorreto da devolução no domingo, confirmado por dois casos de teste distintos.
- **Defeito 03:** Data de devolução incorreta para visitantes, decorrente do prazo incorreto retornado pelo método `prazoDias` (Defeito 01).

A revisão aprimorou a qualidade dos casos de teste e confirmou as causas identificadas durante a análise de caixa-branca, sem modificar o código-fonte de produção.

## Método: limiteEmprestimos(TipoUsuario tipo)

**Técnica:** Partição de equivalência.

| Classe | Entrada | Resultado esperado | Teste |
|---|---|---|---|
| CE1 — Válida | ALUNO | 3 | alunoDeveTerLimiteDe3Emprestimos |
| CE2 — Válida | PROFESSOR | 8 | professorDeveTerLimiteDe8Emprestimos |
| CE3 — Válida | VISITANTE | 1 | visitanteDeveTerLimiteDe1Emprestimo |
| CE4 — Inválida | null | IllegalArgumentException | tipoNuloEmLimiteEmprestimosDeveLancarExcecao |

**Análise de valor-limite:** Não aplicável à entrada, pois o método recebe um enum sem intervalo numérico.

**Critério de aprovação:** O método deve retornar o limite correspondente ao tipo de usuário e lançar `IllegalArgumentException` para tipo nulo.

**Resultado da execução:** Foram executados quatro testes,
todos aprovados. Nenhum defeito foi identificado nos casos testados.

## Método: multaCentavos(TipoUsuario tipo, int diasAtraso)

**Técnicas:** Partição de equivalência e análise de valores-limite.

### Classes de equivalência

| Classe | Descrição | Resultado esperado |
|---|---|---|
| CE1 — Válida | ALUNO ou VISITANTE sem atraso | 0 centavos |
| CE2 — Válida | ALUNO ou VISITANTE com 1 a 10 dias de atraso | 100 centavos por dia |
| CE3 — Válida | ALUNO ou VISITANTE com 11 a 29 dias | 1000 + 200 por dia excedente |
| CE4 — Válida | ALUNO ou VISITANTE com 30 ou mais dias | 5000 centavos |
| CE5 — Válida | PROFESSOR com 0 a 3 dias de atraso | 0 centavos |
| CE6 — Válida | PROFESSOR com 4 a 13 dias de atraso | 100 centavos por dia após a carência |
| CE7 — Válida | PROFESSOR com 14 a 32 dias de atraso | 1000 + 200 por dia cobrado excedente |
| CE8 — Válida | PROFESSOR com 33 ou mais dias de atraso | 5000 centavos |
| CE9 — Inválida | Dias de atraso negativos | IllegalArgumentException |
| CE10 — Inválida | Tipo de usuário nulo | IllegalArgumentException |

### Análise de valores-limite

- **Início da cobrança:** 0 e 1 dia de atraso.
- **Mudança de faixa:** 9, 10, 11 e 12 dias cobrados.
- **Teto da multa:** 29, 30 e 31 dias cobrados.
- **Carência dos professores:** 2, 3 e 4 dias de atraso.
- **Mudança de faixa dos professores:** 13 e 14 dias de atraso.
- **Teto dos professores:** 33 dias de atraso.
- **Entrada inválida:** -1 dia de atraso.

**Critério de aprovação:** O valor deve corresponder às faixas previstas na especificação, respeitando a carência de professores, o teto de 5000 centavos por empréstimo e as exceções para entradas inválidas.

**Testes implementados:** 19 casos, identificados de CT01 a CT19.

**Resultado da execução:** Foram executados 19 testes, dos quais 10 passaram e 9 falharam, sem erros de execução.

**Defeitos identificados:**
- Cobrança incorreta na mudança de faixa de 10 para 11 dias cobrados.
- Aplicação incorreta da carência de três dias para professores.
- Multas superiores ao teto máximo de 5000 centavos.
- Ausência de exceção para dias negativos.

As nove falhas foram agrupadas em quatro comportamentos incorretos, documentados nos Defeitos 04 a 07 do arquivo `DEFEITOS.md`.

## Método: podeEmprestar(TipoUsuario tipo, int emprestimosAtivos, int multaPendenteCentavos, boolean possuiAtraso)

**Técnicas:** Partição de equivalência e análise de valores-limite.

### Classes de equivalência

| Classe | Descrição | Resultado esperado |
|---|---|---|
| CE1 — Válida | Empréstimos ativos abaixo do limite, multa até 1000 e sem atraso | true |
| CE2 — Válida | Empréstimos ativos iguais ao limite | false |
| CE3 — Válida | Empréstimos ativos acima do limite | false |
| CE4 — Válida | Multa pendente superior a 1000 centavos | false |
| CE5 — Válida | Usuário possui empréstimo em atraso | false |
| CE6 — Válida | Mais de uma condição impeditiva | false |
| CE7 — Inválida | Quantidade negativa de empréstimos ativos | IllegalArgumentException |
| CE8 — Inválida | Multa pendente negativa | IllegalArgumentException |
| CE9 — Inválida | Tipo de usuário nulo | IllegalArgumentException |

### Análise de valores-limite

| Fronteira | Valores testados | Resultados esperados |
|---|---|---|
| Limite de ALUNO (3) | 2, 3, 4 | true, false, false |
| Limite de PROFESSOR (8) | 7, 8, 9 | true, false, false |
| Limite de VISITANTE (1) | 0, 1, 2 | true, false, false |
| Multa máxima permitida (1000) | 999, 1000, 1001 | true, true, false |
| Mínimo válido de empréstimos | -1, 0 | Exceção, true |
| Mínimo válido de multa | -1, 0 | Exceção, true |

### Casos de teste implementados

| Teste | Entrada (tipo, ativos, multa, atraso) | Esperado |
|---|---|---|
| alunoSemEmprestimosPodeEmprestar | ALUNO, 0, 0, false | true |
| alunoComDoisEmprestimosPodeEmprestar | ALUNO, 2, 0, false | true |
| alunoComTresEmprestimosNaoPodeEmprestar | ALUNO, 3, 0, false | false |
| alunoComQuatroEmprestimosNaoPodeEmprestar | ALUNO, 4, 0, false | false |
| professorComSeteEmprestimosPodeEmprestar | PROFESSOR, 7, 0, false | true |
| professorComOitoEmprestimosNaoPodeEmprestar | PROFESSOR, 8, 0, false | false |
| professorComNoveEmprestimosNaoPodeEmprestar | PROFESSOR, 9, 0, false | false |
| visitanteSemEmprestimosPodeEmprestar | VISITANTE, 0, 0, false | true |
| visitanteComUmEmprestimoNaoPodeEmprestar | VISITANTE, 1, 0, false | false |
| visitanteComDoisEmprestimosNaoPodeEmprestar | VISITANTE, 2, 0, false | false |
| multaZeroPermiteEmprestimo | ALUNO, 0, 0, false | true |
| multaDe999CentavosPermiteEmprestimo | ALUNO, 0, 999, false | true |
| multaDe1000CentavosPermiteEmprestimo | ALUNO, 0, 1000, false | true |
| multaDe1001CentavosBloqueiaEmprestimo | ALUNO, 0, 1001, false | false |
| usuarioComAtrasoNaoPodeEmprestar | ALUNO, 0, 0, true | false |
| usuarioSemAtrasoPodeEmprestar | ALUNO, 0, 0, false | true |
| usuarioComLimiteAtingidoEMultaAltaNaoPodeEmprestar | ALUNO, 3, 1001, false | false |
| usuarioComMultaAltaEAtrasoNaoPodeEmprestar | ALUNO, 0, 1001, true | false |
| emprestimosNegativosDevemLancarExcecao | ALUNO, -1, 0, false | IllegalArgumentException |
| multaNegativaDeveLancarExcecao | ALUNO, 0, -1, false | IllegalArgumentException |
| tipoNuloEmPodeEmprestarDeveLancarExcecao | null, 0, 0, false | IllegalArgumentException |
| emprestimosNegativosComMultaAltaDevemLancarExcecao | ALUNO, -1, 1001, false | IllegalArgumentException |
| multaNegativaComAtrasoDeveLancarExcecao | ALUNO, 0, -1, true | IllegalArgumentException |

**Critério de aprovação:** O empréstimo deve ser permitido somente quando todas as condições da especificação forem satisfeitas. Entradas inválidas devem gerar `IllegalArgumentException`, independentemente das demais condições.

**Resultado da execução:** Foram executados 23 testes de `podeEmprestar`, dos quais 15 passaram e 8 falharam, sem erros de execução.

As oito falhas foram agrupadas em quatro comportamentos incorretos, documentados nos Defeitos 08 a 11 do arquivo `DEFEITOS.md`.

**Defeitos identificados:**
- Empréstimos permitidos mesmo quando o limite de empréstimos ativos foi atingido.
- Empréstimos permitidos com multa pendente superior a 1000 centavos.
- Empréstimos permitidos mesmo quando o usuário possui atraso.
- Ausência de exceção para multa pendente negativa.

**Observação:** Um dos testes também demonstrou comportamento incorreto quando o limite de empréstimos e o limite de multa são violados simultaneamente.

## Método: podeRenovar(TipoUsuario tipo, int renovacoesFeitas, boolean possuiReserva, boolean emAtraso)

**Técnicas:** Partição de equivalência e análise de valores-limite.

### Classes de equivalência

| Classe | Descrição | Resultado esperado |
|---|---|---|
| CE1 — Válida | ALUNO com 0 ou 1 renovação, sem reserva e sem atraso | true |
| CE2 — Válida | ALUNO com 2 ou mais renovações | false |
| CE3 — Válida | PROFESSOR com 0 a 2 renovações, sem reserva e sem atraso | true |
| CE4 — Válida | PROFESSOR com 3 ou mais renovações | false |
| CE5 — Válida | VISITANTE com quantidade válida de renovações | false |
| CE6 — Válida | Usuário com reserva existente | false |
| CE7 — Válida | Usuário com empréstimo em atraso | false |
| CE8 — Válida | Múltiplas condições impeditivas | false |
| CE9 — Inválida | Quantidade negativa de renovações | IllegalArgumentException |
| CE10 — Inválida | Tipo de usuário nulo | IllegalArgumentException |

### Análise de valores-limite

| Fronteira | Valores testados | Resultados esperados |
|---|---|---|
| Limite de ALUNO (2) | 1, 2, 3 | true, false, false |
| Limite de PROFESSOR (3) | 2, 3 | true, false |
| Mínimo válido de renovações | -1, 0 | Exceção, comportamento conforme tipo |
| Proibição para VISITANTE | 0, 1 | false, false |

### Casos de teste implementados

| Teste | Entrada (tipo, renovações, reserva, atraso) | Esperado |
|---|---|---|
| renovarAlunoSemRenovacoesDevePermitir | ALUNO, 0, false, false | true |
| renovarAlunoComUmaRenovacaoDevePermitir | ALUNO, 1, false, false | true |
| renovarAlunoComDuasRenovacoesDeveBloquear | ALUNO, 2, false, false | false |
| renovarAlunoComTresRenovacoesDeveBloquear | ALUNO, 3, false, false | false |
| renovarProfessorSemRenovacoesDevePermitir | PROFESSOR, 0, false, false | true |
| renovarProfessorComUmaRenovacaoDevePermitir | PROFESSOR, 1, false, false | true |
| renovarProfessorComDuasRenovacoesDevePermitir | PROFESSOR, 2, false, false | true |
| renovarProfessorComTresRenovacoesDeveBloquear | PROFESSOR, 3, false, false | false |
| renovarVisitanteSemRenovacoesDeveBloquear | VISITANTE, 0, false, false | false |
| renovarVisitanteComUmaRenovacaoDeveBloquear | VISITANTE, 1, false, false | false |
| renovarVisitanteComReservaDeveBloquear | VISITANTE, 0, true, false | false |
| renovarVisitanteEmAtrasoDeveBloquear | VISITANTE, 0, false, true | false |
| renovarAlunoComReservaDeveBloquear | ALUNO, 0, true, false | false |
| renovarAlunoEmAtrasoDeveBloquear | ALUNO, 0, false, true | false |
| renovarProfessorComReservaDeveBloquear | PROFESSOR, 0, true, false | false |
| renovarProfessorEmAtrasoDeveBloquear | PROFESSOR, 0, false, true | false |
| renovarAlunoSemReservaESemAtrasoDevePermitir | ALUNO, 1, false, false | true |
| renovarAlunoComReservaEAtrasoDeveBloquear | ALUNO, 0, true, true | false |
| renovarProfessorNoLimiteComReservaDeveBloquear | PROFESSOR, 3, true, false | false |
| renovarAlunoNoLimiteEmAtrasoDeveBloquear | ALUNO, 2, false, true | false |
| renovarComQuantidadeNegativaDeveLancarExcecao | ALUNO, -1, false, false | IllegalArgumentException |
| renovarComTipoNuloDeveLancarExcecao | null, 0, false, false | IllegalArgumentException |
| renovarVisitanteComQuantidadeNegativaDeveLancarExcecao | VISITANTE, -1, false, false | IllegalArgumentException |

**Critério de aprovação:** A renovação deve ser permitida apenas para alunos e professores abaixo de seus respectivos limites, sem reserva e sem atraso. Visitantes não podem renovar. Entradas inválidas devem lançar `IllegalArgumentException`.

**Resultado da execução:** Foram executados 23 testes, dos quais 20 passaram e 3 falharam, sem erros de execução.

**Defeitos identificados:**
- Professor consegue renovar mesmo após atingir o limite de três renovações.
- Visitantes conseguem renovar empréstimos, apesar de a especificação proibir essa operação.

As três falhas foram agrupadas em dois comportamentos incorretos, documentados nos Defeitos 12 e 13 do arquivo `DEFEITOS.md`.

Os demais testes passaram, incluindo os casos de reserva existente, empréstimo em atraso, entradas inválidas e limite de renovação para alunos.

## Método: multaTotalCentavos(TipoUsuario tipo, int[] diasAtrasoPorEmprestimo)

**Técnicas:** Partição de equivalência e análise de valores-limite.

### Classes de equivalência

| Classe | Descrição | Resultado esperado |
|---|---|---|
| CE1 — Válida | Array vazio | 0 |
| CE2 — Válida | Um ou mais empréstimos sem atraso | 0 |
| CE3 — Válida | Um empréstimo com atraso | Multa individual conforme especificação |
| CE4 — Válida | Vários empréstimos com atraso | Soma das multas individuais |
| CE5 — Válida | PROFESSOR com empréstimos dentro da carência | 0 |
| CE6 — Válida | PROFESSOR com atrasos superiores à carência | Soma considerando os três dias de carência |
| CE7 — Válida | Multa individual acima do teto de 5000 centavos | Multa individual limitada a 5000 |
| CE8 — Válida | Soma das multas inferior a 10000 centavos | Soma calculada |
| CE9 — Válida | Soma das multas igual a 10000 centavos | 10000 |
| CE10 — Válida | Soma das multas superior a 10000 centavos | 10000 |
| CE11 — Inválida | Array nulo | IllegalArgumentException |
| CE12 — Inválida | Tipo de usuário nulo | IllegalArgumentException |
| CE13 — Inválida | Array contendo dias negativos | IllegalArgumentException |

### Análise de valores-limite

| Fronteira | Valores ou situações testadas | Resultado esperado |
|---|---|---|
| Quantidade de empréstimos | 0, 1 e vários | Soma correspondente |
| Início do atraso | 0 e 1 dia | 0 e 100 centavos para ALUNO |
| Mudança de faixa individual | 10 e 11 dias | 1000 e 1200 centavos |
| Carência de PROFESSOR | 3 e 4 dias | 0 e 100 centavos |
| Teto individual | 30 e 31 dias para ALUNO | 5000 em ambos |
| Teto total | Soma inferior, igual e superior a 10000 | Soma ou 10000 |
| Entrada negativa | -1 dia | IllegalArgumentException |

### Casos de teste implementados

| Teste | Entrada | Esperado |
|---|---|---:|
| multaTotalArrayVazioDeveSerZero | ALUNO, [] | 0 |
| multaTotalUmEmprestimoSemAtrasoDeveSerZero | ALUNO, [0] | 0 |
| multaTotalVariosEmprestimosSemAtrasoDeveSerZero | ALUNO, [0,0,0] | 0 |
| multaTotalAlunoComUmDiaDeAtraso | ALUNO, [1] | 100 |
| multaTotalAlunoComDezDiasDeAtraso | ALUNO, [10] | 1000 |
| multaTotalAlunoComOnzeDiasDeAtraso | ALUNO, [11] | 1200 |
| multaTotalAlunoComTresEmprestimos | ALUNO, [5,10,11] | 2700 |
| multaTotalAlunoComEmprestimosDeUmDia | ALUNO, [1,1,1] | 300 |
| multaTotalAlunoComMultaIndividualLimitada | ALUNO, [31] | 5000 |
| multaTotalProfessorDentroDaCarencia | PROFESSOR, [1,2,3] | 0 |
| multaTotalProfessorAposCarencia | PROFESSOR, [4] | 100 |
| multaTotalProfessorComTresEmprestimos | PROFESSOR, [3,4,14] | 1300 |
| multaTotalProfessorComMultaIndividualLimitada | PROFESSOR, [34] | 5000 |
| multaTotalVisitanteComUmEmprestimo | VISITANTE, [1] | 100 |
| multaTotalVisitanteComDoisEmprestimos | VISITANTE, [5,11] | 1700 |
| multaTotalAbaixoDoTeto | ALUNO, [29,29,1] | 9700 |
| multaTotalExatamenteNoTeto | ALUNO, [30,30] | 10000 |
| multaTotalAcimaDoTetoDeveLimitar | ALUNO, [30,30,1] | 10000 |
| multaTotalTresEmprestimosNoMaximo | ALUNO, [30,30,30] | 10000 |
| multaTotalDoisEmprestimosComAtrasoExtremo | ALUNO, [100,100] | 10000 |
| multaTotalArrayNuloDeveLancarExcecao | ALUNO, null | Exceção |
| multaTotalTipoNuloDeveLancarExcecao | null, [1] | Exceção |
| multaTotalElementoNegativoDeveLancarExcecao | ALUNO, [5,-1,10] | Exceção |
| multaTotalPrimeiroElementoNegativoDeveLancarExcecao | ALUNO, [-1,5] | Exceção |

**Critério de aprovação:** O método deve somar corretamente as multas individuais de cada empréstimo, respeitar o limite individual de 5000 centavos, aplicar o teto total de 10000 centavos e lançar `IllegalArgumentException` para entradas inválidas.

**Resultado da execução:** Foram executados 24 testes, dos quais 6 passaram e 18 falharam, sem erros de execução.

**Defeitos identificados:**
- Cálculo incorreto da multa total para um único empréstimo.
- Soma incorreta das multas de vários empréstimos.
- Aplicação incorreta das regras de carência para professores.
- Resultados incorretos em cenários que atingem ou ultrapassam o teto total de 10000 centavos.
- Ausência de exceção para arrays contendo dias negativos.

As 18 falhas foram agrupadas em cinco comportamentos incorretos, documentados nos Defeitos 14 a 18 do arquivo `DEFEITOS.md`.

**Observação:** Algumas divergências podem estar relacionadas a defeitos já identificados em `multaCentavos`. Entretanto, os testes foram realizados exclusivamente pela interface pública, sem acesso à implementação interna.


## Resultado consolidado — Fase 1

A suíte de testes de caixa-preta foi executada utilizando Java, JUnit 5 e Maven, considerando as regras estabelecidas na especificação do sistema de biblioteca.

Foram implementados 105 testes na classe `RegrasBibliotecaTest`, além de um teste fornecido em `ExemploTest`, totalizando 106 testes.

| Método | Testes executados | Aprovados | Falhas |
|---|---:|---:|---:|
| prazoDias | 4 | 3 | 1 |
| dataDevolucao | 8 | 6 | 2 |
| limiteEmprestimos | 4 | 4 | 0 |
| multaCentavos | 19 | 10 | 9 |
| podeEmprestar | 23 | 15 | 8 |
| podeRenovar | 23 | 20 | 3 |
| multaTotalCentavos | 24 | 6 | 18 |
| ExemploTest | 1 | 1 | 0 |
| **Total** | **106** | **65** | **41** |

**Comando de execução:** `mvn test`

**Resultado:** 106 testes executados, 41 falhas, 0 erros e 0 testes ignorados.

As falhas foram analisadas por comparação entre o comportamento observado e o resultado esperado pela especificação. Os comportamentos incorretos foram agrupados e documentados no arquivo `DEFEITOS.md`.

Os testes foram desenvolvidos sem acesso à implementação interna da biblioteca, utilizando técnicas de partição de equivalência e análise de valores-limite.

A execução do Maven apresentou `BUILD SUCCESS` apesar das falhas de testes, devido à configuração do projeto. Portanto, a avaliação dos resultados foi realizada pelos relatórios do JUnit/Surefire, e não apenas pelo status final do build.