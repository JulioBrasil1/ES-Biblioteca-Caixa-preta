# Defeitos encontrados — Sistema Biblioteca

## Fase 1 — Testes de caixa-preta

### Defeito 01 — Prazo incorreto para visitantes

- **Método:** `prazoDias`
- **Entrada:** `TipoUsuario.VISITANTE`
- **Resultado esperado:** 7 dias
- **Resultado obtido:** 10 dias
- **Técnica utilizada:** Partição de equivalência
- **Classe de equivalência:** Válida — usuário do tipo VISITANTE
- **Teste responsável:** `RegrasBibliotecaTest.visitanteDeveTerPrazoDe7Dias`
- **Situação:** Defeito identificado

**Descrição:** O sistema retorna 10 dias como prazo de empréstimo para visitantes, contrariando a especificação do Anexo A, que estabelece 7 dias.

### Defeito 02 — Ajuste incorreto da devolução no domingo

- **Fase:** Identificado na Fase 1 e revisado na Fase 2.
- **Método:** `dataDevolucao`
- **Técnicas:** Análise de valores-limite e análise estrutural de caixa-branca.
- **Situação:** Defeito confirmado experimentalmente.

#### Evidências revisadas na Fase 2

| Tipo | Data de retirada | Devolução inicialmente calculada | Esperado | Obtido |
|---|---|---|---|---|
| PROFESSOR | 02/10/2026 | 01/11/2026 (domingo) | 02/11/2026 | 01/11/2026 |
| PROFESSOR | 01/11/2026 | 01/12/2026 (terça-feira) | 01/12/2026 | 02/12/2026 |

**Testes responsáveis:**

- `devolucaoNoDomingoDeveIrParaSegunda`
- `retiradaNoDomingoComDevolucaoNaTercaDeveManterData`

**Descrição:** A especificação determina que a data de devolução seja adiada em um dia somente quando a data calculada cair em domingo.

No primeiro caso, o sistema mantém a devolução no domingo, quando deveria transferi-la para segunda-feira.

No segundo caso, o sistema adiciona um dia indevidamente a uma devolução prevista para terça-feira, pois a retirada ocorreu em um domingo.

#### Causa identificada na análise de caixa-branca

A implementação verifica o dia da semana da variável `retirada`, em vez de verificar o dia da semana da variável `devolucao`.

Essa utilização incorreta da variável provoca duas manifestações do mesmo defeito:

- Ausência de ajuste quando a devolução ocorre no domingo, mas a retirada não.
- Ajuste indevido quando a retirada ocorre no domingo, mas a devolução não.

#### Revisão da evidência original

Durante a Fase 2, foi identificada uma inconsistência nas datas utilizadas nos testes originais da Fase 1.

Os casos foram revisados para garantir que os resultados esperados correspondam corretamente à especificação.

A evidência original com resultado esperado incorreto foi substituída por um caso válido, e um teste complementar foi adicionado para demonstrar a segunda manifestação do defeito.

A execução realizada em 28/11/2026 confirmou as duas falhas descritas nesta seção.

O código-fonte de produção não foi alterado. O histórico original da Fase 1 permanece preservado no Git.

### Defeito 03 — Data de devolução incorreta para visitantes

- **Fase:** 1 — Caixa-preta
- **Método:** `dataDevolucao`
- **Entrada:** `LocalDate.of(2026, 11, 2)`, `TipoUsuario.VISITANTE`
- **Resultado esperado:** 09/11/2026
- **Resultado obtido:** 12/11/2026
- **Técnica:** Partição de equivalência
- **Classe:** Válida — usuário VISITANTE
- **Teste:** `visitanteDeveDevolverApos7Dias`

**Descrição:** A especificação estabelece um prazo de sete dias para visitantes, mas a data retornada corresponde a dez dias após a retirada.

**Observação:** Esta falha pode estar relacionada ao Defeito 01, identificado no método `prazoDias`. A causa interna não pode ser confirmada nesta fase de caixa-preta.

### Defeito 04 — Cobrança incorreta na mudança de faixa

- **Método:** `multaCentavos`
- **Entradas:** `(ALUNO, 11)` e `(VISITANTE, 11)`
- **Resultado esperado:** 1200 centavos em ambos os casos
- **Resultado obtido:** 1100 centavos em ambos os casos
- **Técnica:** Análise de valores-limite
- **Fronteira:** 10 para 11 dias cobrados
- **Testes:** `multaAlunoComOnzeDiasDeAtraso`, `multaVisitanteComOnzeDiasDeAtraso`

**Descrição:** A especificação determina que o 11º dia cobrado custe 200 centavos. Entretanto, o sistema retorna 1100 centavos, quando o valor correto seria 1200.

### Defeito 05 — Carência incorreta para professores

- **Método:** `multaCentavos`
- **Entradas e resultados:**

| Dias de atraso | Esperado | Obtido |
|---|---:|---:|
| 3 | 0 | 100 |
| 4 | 100 | 200 |
| 13 | 1000 | 1100 |
| 14 | 1200 | 1400 |

- **Técnicas:** Partição de equivalência e análise de valores-limite
- **Fronteiras:** Fim da carência e mudança de faixa após a carência
- **Testes:** `multaProfessorComTresDiasDeAtraso`, `multaProfessorComQuatroDiasDeAtraso`, `multaProfessorComTrezeDiasDeAtraso`, `multaProfessorComQuatorzeDiasDeAtraso`

**Descrição:** Os resultados não respeitam a carência de três dias prevista para professores. Foram observadas cobranças antecipadas e valores incorretos após a carência.

### Defeito 06 — Multa ultrapassa o teto máximo

- **Método:** `multaCentavos`
- **Entradas:** `(ALUNO, 31)` e `(PROFESSOR, 33)`
- **Resultado esperado:** 5000 centavos em ambos os casos
- **Resultado obtido:** 5200 centavos em ambos os casos
- **Técnica:** Análise de valores-limite
- **Fronteira:** Teto máximo de 5000 centavos
- **Testes:** `multaAlunoComTrintaEUmDiasDeAtraso`, `multaProfessorComTrintaETresDiasDeAtraso`

**Descrição:** O método permite que a multa ultrapasse o limite máximo de 5000 centavos por empréstimo, contrariando a especificação.

### Defeito 07 — Dias negativos não geram exceção

- **Método:** `multaCentavos`
- **Entrada:** `(ALUNO, -1)`
- **Resultado esperado:** `IllegalArgumentException`
- **Resultado obtido:** Nenhuma exceção lançada
- **Técnicas:** Partição de equivalência inválida e análise de valor-limite
- **Fronteira:** -1 dia, imediatamente abaixo do mínimo válido (0)
- **Teste:** `multaComDiasNegativosDeveLancarExcecao`

**Descrição:** O método aceita um número negativo de dias de atraso sem lançar a exceção exigida pela especificação.

### Defeito 08 — Empréstimo permitido com limite atingido

- **Método:** `podeEmprestar`
- **Entradas e resultados:**

| Entrada (tipo, ativos, multa, atraso) | Esperado | Obtido |
|---|---|---|
| ALUNO, 3, 0, false | false | true |
| PROFESSOR, 8, 0, false | false | true |
| VISITANTE, 1, 0, false | false | true |

- **Técnica:** Análise de valores-limite
- **Fronteiras:** 3 empréstimos para ALUNO, 8 para PROFESSOR e 1 para VISITANTE
- **Testes:** `alunoComTresEmprestimosNaoPodeEmprestar`, `professorComOitoEmprestimosNaoPodeEmprestar`, `visitanteComUmEmprestimoNaoPodeEmprestar`

**Descrição:** O método permite novos empréstimos mesmo quando o usuário já atingiu o limite máximo de empréstimos ativos estabelecido pela especificação.

### Defeito 09 — Multa superior ao limite não bloqueia empréstimo

- **Método:** `podeEmprestar`
- **Entrada:** `(ALUNO, 0, 1001, false)`
- **Resultado esperado:** false
- **Resultado obtido:** true
- **Técnica:** Análise de valores-limite
- **Fronteira:** 1000 para 1001 centavos
- **Teste:** `multaDe1001CentavosBloqueiaEmprestimo`

**Descrição:** A especificação permite novos empréstimos somente quando a multa pendente é menor ou igual a 1000 centavos. O sistema permite empréstimos com 1001 centavos de multa pendente.

### Defeito 10 — Usuário com atraso pode realizar novo empréstimo

- **Método:** `podeEmprestar`
- **Entrada:** `(ALUNO, 0, 0, true)`
- **Resultado esperado:** false
- **Resultado obtido:** true
- **Técnica:** Partição de equivalência
- **Classe:** Válida — usuário com empréstimo em atraso
- **Teste:** `usuarioComAtrasoNaoPodeEmprestar`

**Descrição:** O sistema permite um novo empréstimo mesmo quando o parâmetro `possuiAtraso` é verdadeiro, contrariando a especificação.

### Defeito 11 — Multa pendente negativa não gera exceção

- **Método:** `podeEmprestar`
- **Entradas:** `(ALUNO, 0, -1, false)` e `(ALUNO, 0, -1, true)`
- **Resultado esperado:** IllegalArgumentException
- **Resultado obtido:** Nenhuma exceção lançada
- **Técnicas:** Partição de equivalência inválida e análise de valores-limite
- **Fronteira:** -1 centavo, imediatamente abaixo do mínimo válido (0)
- **Testes:** `multaNegativaDeveLancarExcecao`, `multaNegativaComAtrasoDeveLancarExcecao`

**Descrição:** O método aceita valores negativos para a multa pendente sem lançar a exceção exigida pela especificação.

### Evidência complementar — Condições impeditivas combinadas

- **Método:** `podeEmprestar`
- **Entrada:** `(ALUNO, 3, 1001, false)`
- **Resultado esperado:** false
- **Resultado obtido:** true
- **Teste:** `usuarioComLimiteAtingidoEMultaAltaNaoPodeEmprestar`

**Descrição:** O sistema permite um empréstimo mesmo quando duas condições impeditivas estão presentes simultaneamente. Essa falha reforça os Defeitos 08 e 09, sem necessariamente representar uma causa independente.

### Defeito 12 — Professor pode renovar após atingir o limite

- **Método:** `podeRenovar`
- **Entrada:** `(PROFESSOR, 3, false, false)`
- **Resultado esperado:** `false`
- **Resultado obtido:** `true`
- **Técnica:** Análise de valores-limite
- **Fronteira:** 3 renovações realizadas, limite máximo permitido para professores
- **Teste:** `renovarProfessorComTresRenovacoesDeveBloquear`

**Descrição:** O sistema permite que um professor realize uma nova renovação mesmo quando já efetuou três renovações. A especificação estabelece que professores podem renovar no máximo três vezes, portanto uma quarta renovação deve ser bloqueada.

### Defeito 13 — Visitantes conseguem renovar empréstimos

- **Método:** `podeRenovar`
- **Entradas e resultados:**

| Entrada (tipo, renovações, reserva, atraso) | Esperado | Obtido |
|---|---|---|
| VISITANTE, 0, false, false | false | true |
| VISITANTE, 1, false, false | false | true |

- **Técnica:** Partição de equivalência
- **Classe:** VISITANTE com quantidade válida de renovações
- **Testes:** `renovarVisitanteSemRenovacoesDeveBloquear`, `renovarVisitanteComUmaRenovacaoDeveBloquear`

**Descrição:** O sistema permite renovações para usuários do tipo VISITANTE, contrariando a regra de que visitantes nunca podem renovar empréstimos. O comportamento incorreto foi observado tanto com zero quanto com uma renovação anterior.

### Defeito 14 — Multa total incorreta para um único empréstimo

- **Método:** `multaTotalCentavos`
- **Entradas e resultados:**

| Entrada | Esperado | Obtido |
|---|---:|---:|
| ALUNO, [1] | 100 | 0 |
| ALUNO, [10] | 1000 | 0 |
| ALUNO, [11] | 1200 | 0 |
| ALUNO, [31] | 5000 | 0 |
| PROFESSOR, [4] | 100 | 0 |
| PROFESSOR, [34] | 5000 | 0 |
| VISITANTE, [1] | 100 | 0 |

- **Técnicas:** Partição de equivalência e análise de valores-limite
- **Testes:** `multaTotalAlunoComUmDiaDeAtraso`, `multaTotalAlunoComDezDiasDeAtraso`, `multaTotalAlunoComOnzeDiasDeAtraso`, `multaTotalAlunoComMultaIndividualLimitada`, `multaTotalProfessorAposCarencia`, `multaTotalProfessorComMultaIndividualLimitada`, `multaTotalVisitanteComUmEmprestimo`

**Descrição:** O método retorna zero em diversos cenários com um único empréstimo em atraso, mesmo quando a especificação determina cobrança de multa positiva.

### Defeito 15 — Soma incorreta das multas de vários empréstimos

- **Método:** `multaTotalCentavos`
- **Entradas e resultados:**

| Entrada | Esperado | Obtido |
|---|---:|---:|
| ALUNO, [1,1,1] | 300 | 200 |
| ALUNO, [5,10,11] | 2700 | 2100 |
| VISITANTE, [5,11] | 1700 | 1100 |
| ALUNO, [29,29,1] | 9700 | 4900 |

- **Técnica:** Partição de equivalência
- **Classe:** Vários empréstimos com atraso
- **Testes:** `multaTotalAlunoComEmprestimosDeUmDia`, `multaTotalAlunoComTresEmprestimos`, `multaTotalVisitanteComDoisEmprestimos`, `multaTotalAbaixoDoTeto`

**Descrição:** O método não retorna a soma correta das multas individuais de todos os empréstimos. Foram observados valores inferiores aos estabelecidos pela especificação.

### Defeito 16 — Cálculo incorreto de multas totais envolvendo professores

- **Método:** `multaTotalCentavos`
- **Entradas e resultados:**

| Entrada | Esperado | Obtido |
|---|---:|---:|
| PROFESSOR, [1,2,3] | 0 | 100 |
| PROFESSOR, [3,4,14] | 1300 | 1600 |

- **Técnicas:** Partição de equivalência e análise de valores-limite
- **Fronteira:** Carência de três dias
- **Testes:** `multaTotalProfessorDentroDaCarencia`, `multaTotalProfessorComTresEmprestimos`

**Descrição:** O método apresenta resultados incorretos para professores, inclusive quando todos os empréstimos estão dentro do período de carência. O comportamento também pode estar relacionado ao defeito de carência identificado anteriormente em `multaCentavos`.

### Defeito 17 — Resultado incorreto quando a soma atinge ou ultrapassa o teto total

- **Método:** `multaTotalCentavos`
- **Entradas e resultados:**

| Entrada | Esperado | Obtido |
|---|---:|---:|
| ALUNO, [30,30] | 10000 | 5000 |
| ALUNO, [30,30,1] | 10000 | 5100 |
| ALUNO, [100,100] | 10000 | 5000 |

- **Técnica:** Análise de valores-limite
- **Fronteira:** Teto total de 10000 centavos
- **Testes:** `multaTotalExatamenteNoTeto`, `multaTotalAcimaDoTetoDeveLimitar`, `multaTotalDoisEmprestimosComAtrasoExtremo`

**Descrição:** O método retorna valores inferiores a 10000 centavos em cenários cuja soma correta atinge ou ultrapassa esse limite. Os resultados são compatíveis com problemas na totalização das multas.

### Defeito 18 — Elementos negativos não geram exceção

- **Método:** `multaTotalCentavos`
- **Entradas:** `(ALUNO, [5,-1,10])` e `(ALUNO, [-1,5])`
- **Resultado esperado:** `IllegalArgumentException`
- **Resultado obtido:** Nenhuma exceção lançada
- **Técnicas:** Partição de equivalência inválida e análise de valores-limite
- **Fronteira:** -1 dia
- **Testes:** `multaTotalElementoNegativoDeveLancarExcecao`, `multaTotalPrimeiroElementoNegativoDeveLancarExcecao`

**Descrição:** O método aceita arrays contendo quantidades negativas de dias de atraso sem lançar a exceção exigida pela especificação, independentemente de o valor negativo aparecer no início ou no meio do array.

---

## Fase 2 — Testes de caixa-branca

### 1. Objetivo

A Fase 2 teve como objetivo aprofundar a investigação dos defeitos identificados durante os testes de caixa-preta, utilizando a análise estrutural do código-fonte disponibilizado pelo professor.

A análise permitiu identificar causas internas, confirmar hipóteses levantadas na Fase 1, isolar comportamentos incorretos e verificar a propagação de defeitos entre métodos.

Foram preservados os 18 grupos de defeitos anteriormente registrados, evitando a duplicação de registros referentes a uma mesma causa.

### 2. Classificação das descobertas

As descobertas da Fase 2 foram classificadas em três categorias:

- **Confirmação:** novas evidências experimentais de defeitos anteriormente identificados.
- **Nova manifestação:** comportamento incorreto adicional associado a um defeito existente.
- **Causa interna identificada na Fase 2:** problema estrutural cuja identificação ou confirmação foi possibilitada pelo acesso ao código-fonte.

Essa classificação permite distinguir os resultados obtidos exclusivamente na Fase 2 daqueles que já haviam sido registrados durante os testes de caixa-preta.

### 3. Evidências complementares de multaCentavos

#### Evidência CB01 — Atraso negativo para professor

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaCentavos`.
- **Entrada:** `(PROFESSOR, -1)`.
- **Resultado esperado:** `IllegalArgumentException`.
- **Resultado obtido:** Nenhuma exceção lançada.
- **Teste:** `cbMultaProfessorComAtrasoNegativoDeveLancarExcecao`.
- **Defeito relacionado:** 07.
- **Classificação:** Confirmação em outra classe de usuário.

**Descrição:** O método não valida a quantidade negativa de dias antes de aplicar a carência do professor. A utilização de `Math.max` pode mascarar a entrada inválida, transformando o valor em zero sem lançar a exceção exigida.

#### Evidência CB02 — Atraso negativo para visitante

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaCentavos`.
- **Entrada:** `(VISITANTE, -1)`.
- **Resultado esperado:** `IllegalArgumentException`.
- **Resultado obtido:** Nenhuma exceção lançada.
- **Teste:** `cbMultaVisitanteComAtrasoNegativoDeveLancarExcecao`.
- **Defeito relacionado:** 07.
- **Classificação:** Confirmação em outra classe de usuário.

**Descrição:** A ausência de validação dos dias negativos também afeta visitantes. A análise do código demonstra que a entrada negativa pode resultar diretamente em uma multa negativa.

#### Evidência CB03 — Carência incorreta com doze dias de atraso

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaCentavos`.
- **Entrada:** `(PROFESSOR, 12)`.
- **Resultado esperado:** 900 centavos.
- **Resultado obtido:** 1000 centavos.
- **Teste:** `cbMultaProfessorComDozeDiasDeveRespeitarCarencia`.
- **Defeito relacionado:** 05.
- **Classificação:** Confirmação.

**Descrição:** O código desconta apenas dois dias de carência, embora a especificação determine três. Consequentemente, são cobrados dez dias em vez de nove.

#### Evidência CB04 — Cobrança incorreta próxima ao teto individual

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaCentavos`.
- **Entrada:** `(PROFESSOR, 32)`.
- **Resultado esperado:** 4800 centavos.
- **Resultado obtido:** 5000 centavos.
- **Teste:** `cbMultaProfessorComTrintaEDoisDiasDeveSer4800`.
- **Defeito relacionado:** 05.
- **Classificação:** Confirmação.

**Descrição:** Com a carência correta de três dias, deveriam ser cobrados 29 dias. A implementação considera 30 dias cobrados, produzindo uma diferença de 200 centavos.

Esse caso demonstra o impacto da carência incorreta próximo ao teto individual, sem depender de uma multa superior ao limite máximo.

#### Evidência CB05 — Visitante com multa superior ao teto

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaCentavos`.
- **Entrada:** `(VISITANTE, 31)`.
- **Resultado esperado:** 5000 centavos.
- **Resultado obtido:** 5200 centavos.
- **Teste:** `cbMultaVisitanteComTrintaEUmDiasDeveRespeitarTeto`.
- **Defeito relacionado:** 06.
- **Classificação:** Confirmação em outra classe de usuário.

**Descrição:** A ausência de aplicação do teto individual também afeta visitantes, confirmando que o problema não está restrito aos tipos de usuário anteriormente testados.

### 4. Evidências complementares de podeRenovar

Os sete testes estruturais complementares desenvolvidos para o método `podeRenovar` foram aprovados.

Entretanto, esses resultados não invalidam os Defeitos 12 e 13, anteriormente identificados.

A análise estrutural confirmou que a implementação utiliza a seguinte definição de limite:

```java
int maximo = (tipo == TipoUsuario.PROFESSOR) ? 4 : 2;
```

Essa expressão estabelece quatro renovações para professores e duas para os demais usuários, contrariando os limites previstos na especificação.

Os testes complementares demonstraram que:

- Professores com quatro ou cinco renovações realizadas são bloqueados.
- Visitantes com duas renovações realizadas são bloqueados.
- Quantidades negativas de renovações são rejeitadas.
- A existência de reserva ou atraso pode bloquear a renovação, mesmo quando o limite definido internamente está incorreto.

Esses comportamentos demonstram que outras condições podem mascarar os Defeitos 12 e 13 em determinadas combinações de entrada.

Nenhum novo grupo de defeitos foi registrado para esse método.

### 5. Evidências complementares de multaTotalCentavos

#### Evidência CB14 — Primeiro elemento do vetor desconsiderado

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(ALUNO, [5,0])`.
- **Resultado esperado:** 500 centavos.
- **Resultado obtido:** 0 centavos.
- **Teste:** `cbMultaTotalPrimeiroElementoDeveSerConsiderado`.
- **Defeitos relacionados:** 14 e 15.
- **Classificação:** Confirmação isolada da causa interna.

**Descrição:** A implementação inicia a repetição no índice 1, ignorando o elemento de índice 0.

O teste complementar CB15, utilizando a entrada `(ALUNO, [0,5])`, retorna corretamente 500 centavos.

A comparação entre os dois casos demonstra que a posição do elemento influencia indevidamente o resultado da totalização.

#### Evidência CB18 — Utilização incorreta do teto acumulado

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(ALUNO, [0,30,30,1])`.
- **Resultado esperado:** 10000 centavos.
- **Resultado obtido:** 5000 centavos.
- **Teste:** `cbMultaTotalAcimaDoTetoComPrimeiroZero`.
- **Defeito relacionado:** 17.
- **Classificação:** Causa interna distinta confirmada exclusivamente na Fase 2.

**Descrição:** O primeiro elemento foi definido como zero para neutralizar o efeito do índice inicial incorreto.

As multas individuais correspondem a:

- Primeiro empréstimo: 0 centavos.
- Segundo empréstimo: 5000 centavos.
- Terceiro empréstimo: 5000 centavos.
- Quarto empréstimo: 100 centavos.

A soma é de 10100 centavos, devendo ser limitada a 10000 centavos.

Entretanto, a implementação utiliza:

```java
if (total > TETO_MULTA_TOTAL_CENTAVOS) {
    total = TETO_MULTA_CENTAVOS;
}
```

A condição verifica corretamente se o total ultrapassa 10000 centavos, mas atribui o teto individual de 5000 centavos em vez do teto acumulado de 10000 centavos.

Os testes complementares CB16, CB17 e CB18 permitiram comparar os seguintes cenários:

| Caso | Entrada | Esperado | Obtido |
|---|---|---:|---:|
| CB16 | ALUNO, [0,29,30,1] | 9900 | 9900 |
| CB17 | ALUNO, [0,30,30] | 10000 | 10000 |
| CB18 | ALUNO, [0,30,30,1] | 10000 | 5000 |

A comparação confirma que o comportamento incorreto ocorre quando a soma ultrapassa o teto acumulado.

Na Fase 1, já haviam sido observados resultados incorretos relacionados à totalização. Entretanto, a utilização da constante inadequada não havia sido isolada experimentalmente.

Essa causa interna foi confirmada exclusivamente na Fase 2 e permanece vinculada ao Defeito 17.

#### Evidência CB19 — Elemento negativo na primeira posição

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(ALUNO, [-1,0])`.
- **Resultado esperado:** `IllegalArgumentException`.
- **Resultado obtido:** Nenhuma exceção lançada.
- **Teste:** `cbMultaTotalNegativoNaPrimeiraPosicaoDeveLancarExcecao`.
- **Defeitos relacionados:** 14, 15 e 18.
- **Classificação:** Confirmação isolada da causa interna.

**Descrição:** O primeiro elemento do vetor é ignorado pela repetição, impedindo que o valor negativo seja processado.

#### Evidência CB20 — Elemento negativo na segunda posição

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(ALUNO, [0,-1])`.
- **Resultado esperado:** `IllegalArgumentException`.
- **Resultado obtido:** Nenhuma exceção lançada.
- **Teste:** `cbMultaTotalNegativoNaSegundaPosicaoDeveLancarExcecao`.
- **Defeitos relacionados:** 07 e 18.
- **Classificação:** Confirmação da propagação de defeito.

**Descrição:** Diferentemente do caso anterior, o elemento negativo é processado pela repetição. Entretanto, o método `multaCentavos` também não valida valores negativos.

A comparação entre CB19 e CB20 demonstra dois mecanismos associados ao Defeito 18:

1. O primeiro elemento não é processado.
2. Os elementos processados não possuem a validação necessária de valores negativos.

#### Evidência CB21 — Propagação da carência incorreta

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(PROFESSOR, [0,3])`.
- **Resultado esperado:** 0 centavos.
- **Resultado obtido:** 100 centavos.
- **Teste:** `cbMultaTotalProfessorDeveRespeitarCarencia`.
- **Defeitos relacionados:** 05 e 16.
- **Classificação:** Confirmação isolada da propagação de defeito.

**Descrição:** O cálculo da multa total utiliza o método `multaCentavos`, que aplica apenas dois dias de carência para professores.

A utilização de zero na primeira posição permite neutralizar o defeito de inicialização do índice e observar especificamente o efeito da carência incorreta.

#### Evidência CB22 — Propagação da tarifa progressiva incorreta

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(ALUNO, [0,11])`.
- **Resultado esperado:** 1200 centavos.
- **Resultado obtido:** 1100 centavos.
- **Teste:** `cbMultaTotalDeveAplicarTarifaProgressiva`.
- **Defeito relacionado:** 04.
- **Classificação:** Manifestação isolada da propagação de defeito na Fase 2.

**Descrição:** O método `multaTotalCentavos` reproduz o erro de mudança de faixa existente em `multaCentavos`.

O primeiro elemento igual a zero permite demonstrar a propagação do defeito sem interferência da inicialização incorreta do índice.

#### Evidência CB23 — Propagação da ausência do teto individual

- **Fase da evidência:** 2 — Caixa-branca.
- **Método:** `multaTotalCentavos`.
- **Entrada:** `(ALUNO, [0,31])`.
- **Resultado esperado:** 5000 centavos.
- **Resultado obtido:** 5200 centavos.
- **Teste:** `cbMultaTotalDeveRespeitarTetoIndividual`.
- **Defeito relacionado:** 06.
- **Classificação:** Manifestação isolada da propagação de defeito na Fase 2.

**Descrição:** A ausência de aplicação do teto individual em `multaCentavos` também afeta o cálculo acumulado.

O método `multaTotalCentavos` utiliza diretamente o valor retornado pelo cálculo individual, permitindo que uma multa superior a 5000 centavos seja incorporada ao total.

### 6. Descobertas específicas da Fase 2

As seguintes descobertas foram identificadas ou confirmadas de maneira isolada durante a análise de caixa-branca.

#### 6.1. Ajuste indevido de devoluções quando a retirada ocorre no domingo

- **Identificação:** Fase 2.
- **Defeito relacionado:** 02.
- **Método:** `dataDevolucao`.
- **Entrada:** PROFESSOR, retirada em 01/11/2026.
- **Resultado esperado:** 01/12/2026.
- **Resultado obtido:** 02/12/2026.
- **Teste:** `retiradaNoDomingoComDevolucaoNaTercaDeveManterData`.

A nova manifestação demonstra que a implementação pode adicionar um dia indevidamente, mesmo quando a devolução calculada não ocorre em domingo.

Essa descoberta foi incorporada ao registro revisado do Defeito 02.

#### 6.2. Constante incorreta na aplicação do teto acumulado

- **Identificação isolada:** Fase 2.
- **Defeito relacionado:** 17.
- **Método:** `multaTotalCentavos`.
- **Teste:** CB18.

A análise estrutural e os testes complementares confirmaram uma causa distinta do problema de inicialização do índice: a atribuição do teto individual quando a soma ultrapassa o teto acumulado.

#### 6.3. Propagação isolada do erro de tarifa progressiva

- **Identificação isolada:** Fase 2.
- **Defeito relacionado:** 04.
- **Método afetado:** `multaTotalCentavos`.
- **Teste:** CB22.

Foi demonstrado que o erro de cálculo do 11º dia cobrado também afeta a totalização das multas, independentemente do primeiro elemento ignorado.

#### 6.4. Propagação isolada da ausência do teto individual

- **Identificação isolada:** Fase 2.
- **Defeito relacionado:** 06.
- **Método afetado:** `multaTotalCentavos`.
- **Teste:** CB23.

Foi demonstrado que a totalização pode incorporar uma multa individual superior ao limite permitido, mesmo quando o teto acumulado ainda não foi atingido.

### 7. Consolidação das causas internas

| Defeito | Causa identificada na análise de caixa-branca |
|---|---|
| 01 | Retorno de 10 dias para visitantes no método `prazoDias`. |
| 02 | Verificação do dia da retirada em vez do dia da devolução calculada. |
| 03 | Utilização do prazo incorreto retornado por `prazoDias`. |
| 04 | Condição `dias <= 11`, incluindo indevidamente o 11º dia na primeira faixa. |
| 05 | Desconto de dois dias de carência em vez de três. |
| 06 | Ausência de aplicação do teto individual de 5000 centavos. |
| 07 | Ausência de validação de dias negativos. |
| 08 | Utilização de `<=` em vez de `<` na comparação do limite de empréstimos. |
| 09 | Utilização inadequada do operador lógico `||` e do limite relacional da multa. |
| 10 | Utilização de `||`, permitindo que uma condição verdadeira mascare a existência de atraso. |
| 11 | Ausência de validação da multa pendente negativa. |
| 12 | Limite interno de quatro renovações para professores. |
| 13 | Aplicação do limite de duas renovações aos visitantes. |
| 14 | Inicialização da repetição no índice 1. |
| 15 | Primeiro elemento ignorado e possíveis erros herdados de `multaCentavos`. |
| 16 | Propagação da carência incorreta e desconsideração do primeiro elemento. |
| 17 | Primeiro elemento ignorado e utilização do teto individual no lugar do teto acumulado. |
| 18 | Primeiro elemento ignorado e ausência de validação dos elementos negativos processados. |

A análise detalhada dessas causas encontra-se no documento `CAIXA-BRANCA.md`, na seção dedicada à investigação das causas dos defeitos.

### 8. Resumo das novas evidências experimentais

| Caso | Método | Esperado | Obtido | Defeitos relacionados |
|---|---|---|---|---|
| CB01 | `multaCentavos` | Exceção | Sem exceção | 07 |
| CB02 | `multaCentavos` | Exceção | Sem exceção | 07 |
| CB03 | `multaCentavos` | 900 | 1000 | 05 |
| CB04 | `multaCentavos` | 4800 | 5000 | 05 |
| CB05 | `multaCentavos` | 5000 | 5200 | 06 |
| CB14 | `multaTotalCentavos` | 500 | 0 | 14 e 15 |
| CB18 | `multaTotalCentavos` | 10000 | 5000 | 17 |
| CB19 | `multaTotalCentavos` | Exceção | Sem exceção | 14, 15 e 18 |
| CB20 | `multaTotalCentavos` | Exceção | Sem exceção | 07 e 18 |
| CB21 | `multaTotalCentavos` | 0 | 100 | 05 e 16 |
| CB22 | `multaTotalCentavos` | 1200 | 1100 | 04 |
| CB23 | `multaTotalCentavos` | 5000 | 5200 | 06 |

Os valores monetários apresentados na tabela estão expressos em centavos.

Além dessas 12 falhas, foi registrada uma falha adicional decorrente do novo teste de `dataDevolucao`, associado ao Defeito 02.

### 9. Resultados consolidados

| Indicador | Fase 1 | Fase 2 |
|---|---:|---:|
| Testes executados | 106 | 130 |
| Testes aprovados | 65 | 76 |
| Falhas | 41 | 54 |
| Erros de execução | 0 | 0 |
| Testes ignorados | 0 | 0 |
| Grupos de defeitos documentados | 18 | 18 |

A Fase 2 acrescentou:

- 23 testes estruturais complementares.
- Um novo teste de `dataDevolucao`.
- 11 testes aprovados adicionais.
- 13 falhas adicionais.
- Novas evidências experimentais e causas internas confirmadas.

O aumento da quantidade de falhas não representa uma deterioração do código-fonte, pois a implementação de produção permaneceu inalterada.

As falhas adicionais decorrem da ampliação e revisão da suíte de testes.

A execução de auditoria realizada em 28/11/2026 confirmou novamente os resultados consolidados, mantendo 100% de cobertura de instruções e ramificações.

### 10. Conclusão

A análise de caixa-branca permitiu aprofundar a investigação dos defeitos registrados na Fase 1, identificando suas causas internas, novas manifestações e relações de dependência.

As descobertas específicas da Fase 2 foram sinalizadas neste documento, mantendo a rastreabilidade com os registros anteriores.

Optou-se por preservar os 18 grupos de defeitos, pois as novas evidências estão associadas a comportamentos incorretos anteriormente documentados ou à propagação desses comportamentos entre métodos.

Isso não significa que existam exatamente 18 causas internas independentes. Alguns grupos compartilham uma mesma causa, enquanto outros envolvem múltiplos problemas estruturais.

O código-fonte de produção não foi corrigido ou modificado, conforme as orientações do professor.

Todos os resultados experimentais foram obtidos por meio da execução dos testes utilizando JUnit 5, Maven e JaCoCo.