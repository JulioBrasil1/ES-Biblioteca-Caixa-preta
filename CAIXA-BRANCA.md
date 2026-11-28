# Fase 2 — Testes de Caixa-Branca

## 1. Objetivo

A segunda fase do projeto tem como objetivo analisar a estrutura interna da classe `RegrasBiblioteca`, utilizando técnicas de teste de caixa-branca.

Diferentemente da Fase 1, na qual os testes foram elaborados exclusivamente com base na especificação funcional, nesta etapa temos acesso ao código-fonte da biblioteca.

A análise contempla:

- Medição da cobertura de instruções e ramificações.
- Construção de grafos de fluxo de controle.
- Cálculo da complexidade ciclomática.
- Identificação de caminhos linearmente independentes.
- Associação dos caminhos aos casos de teste.
- Elaboração de testes estruturais complementares, quando necessários.
- Identificação das causas dos defeitos encontrados na Fase 1.
- Comparação entre a cobertura inicial e a cobertura final.

## 2. Preparação do ambiente

O código-fonte disponibilizado pelo professor foi integrado ao projeto existente, preservando os testes e a documentação produzidos na Fase 1.

As seguintes alterações foram realizadas:

- Remoção da biblioteca compilada `lib/biblioteca-1.0.jar`.
- Substituição do arquivo `pom.xml` pela versão disponibilizada para a Fase 2.
- Inclusão da classe `RegrasBiblioteca.java`.
- Inclusão do enum `TipoUsuario.java`.
- Preservação dos testes de caixa-preta existentes.
- Utilização do JaCoCo para medição da cobertura.

O código-fonte das regras de negócio foi mantido sem correções, conforme as orientações do professor.

### 2.1. Ferramentas utilizadas

| Ferramenta | Versão |
|---|---|
| Java JDK | 17 |
| Apache Maven | 3.10.2 |
| JUnit Jupiter | 5.11.3 |
| Maven Surefire | 3.5.2 |
| JaCoCo | 0.8.12 |
| Visual Studio Code | IDE utilizada |
| Git e GitHub | Controle de versão |

O JDK 17 foi utilizado para garantir a compatibilidade com a versão do JaCoCo disponibilizada pelo professor, sem modificar o arquivo `pom.xml`.

### 2.2. Execução dos testes

Para executar os testes e gerar o relatório de cobertura:

```bash
mvn clean test
```

O relatório HTML é disponibilizado em:

```text
target/site/jacoco/index.html
```

## 3. Cobertura inicial

Antes da elaboração de novos testes de caixa-branca, foram executados os testes desenvolvidos na Fase 1.

O objetivo foi estabelecer uma referência inicial de cobertura para posterior comparação.

### 3.1. Resultado da execução

| Indicador | Resultado |
|---|---:|
| Testes executados | 106 |
| Testes aprovados | 65 |
| Falhas | 41 |
| Erros | 0 |
| Testes ignorados | 0 |

As falhas representam divergências entre os comportamentos esperados pela especificação e os comportamentos apresentados pela implementação.

O Maven está configurado com `testFailureIgnore=true`, permitindo a geração do relatório de cobertura mesmo quando existem falhas nos testes.

### 3.2. Cobertura geral do projeto

| Métrica | Cobertos | Total | Cobertura |
|---|---:|---:|---:|
| Instruções | 204 | 204 | 100% |
| Ramificações | 40 | 40 | 100% |
| Linhas | 50 | 50 | 100% |
| Métodos | 10 | 10 | 100% |
| Classes | 2 | 2 | 100% |

A complexidade total contabilizada pelo JaCoCo foi de 31, sem complexidade não coberta.

**Evidência da cobertura geral:**

![Cobertura inicial geral do projeto](docs/evidencias/jacoco-inicial-geral.png)

### 3.3. Cobertura da classe RegrasBiblioteca

| Métrica | Cobertos | Total | Cobertura |
|---|---:|---:|---:|
| Instruções | 183 | 183 | 100% |
| Ramificações | 40 | 40 | 100% |
| Linhas | 46 | 46 | 100% |
| Métodos | 9 | 9 | 100% |

A complexidade total contabilizada pelo JaCoCo para a classe foi de 30, sem complexidade não coberta.

### 3.4. Cobertura individual dos métodos

| Método | Instruções | Ramificações | Complexidade JaCoCo | Linhas |
|---|---:|---:|---:|---:|
| prazoDias | 100% | 100% | 3 | 5 |
| dataDevolucao | 100% | 100% | 3 | 6 |
| limiteEmprestimos | 100% | 100% | 3 | 5 |
| multaCentavos | 100% | 100% | 3 | 8 |
| podeEmprestar | 100% | 100% | 5 | 4 |
| podeRenovar | 100% | 100% | 6 | 5 |
| multaTotalCentavos | 100% | 100% | 4 | 9 |
| exigirTipo | 100% | 100% | 2 | 3 |
| RegrasBiblioteca (construtor) | 100% | N/A | 1 | 1 |
| **Total** | **100%** | **100%** | **30** | **46** |

**Evidência da cobertura individual:**

![Cobertura inicial da classe RegrasBiblioteca](docs/evidencias/jacoco-inicial-regras-biblioteca.png)

### 3.5. Análise dos resultados iniciais

Os testes de caixa-preta desenvolvidos na Fase 1 atingiram 100% de cobertura de instruções e ramificações antes da inclusão de novos testes de caixa-branca.

Esse resultado indica que as técnicas de partição de equivalência e análise de valor-limite utilizadas anteriormente foram suficientes para exercitar todas as instruções e ramificações contabilizadas pelo JaCoCo.

Entretanto, atingir 100% de cobertura estrutural não garante:

- Ausência de defeitos.
- Correção das regras de negócio.
- Cobertura de todos os caminhos possíveis.
- Cobertura de todas as combinações de entradas.
- Capacidade de detectar todos os defeitos possíveis.

As 41 falhas observadas demonstram que um código pode possuir cobertura estrutural completa e, simultaneamente, apresentar comportamentos incorretos.

Portanto, a análise de caixa-branca será direcionada à identificação dos caminhos independentes, à associação dos testes existentes a esses caminhos e à elaboração de testes complementares que contribuam para o isolamento de defeitos.

## 4. Análise estrutural dos métodos

### 4.1. multaCentavos

#### 4.1.1. Objetivo do método

O método `multaCentavos` é responsável por calcular o valor da multa individual de um empréstimo, considerando o tipo de usuário e a quantidade de dias de atraso.

A análise de caixa-branca permite identificar as decisões internas, os caminhos de execução e as causas dos defeitos observados durante a Fase 1.

#### 4.1.2. Código-fonte analisado

```java
public int multaCentavos(TipoUsuario tipo, int diasAtraso) {
    exigirTipo(tipo);
    int dias = diasAtraso;

    if (tipo == TipoUsuario.PROFESSOR) {
        dias = Math.max(0, diasAtraso - 2);
    }

    int multa;

    if (dias <= 11) {
        multa = dias * 100;
    } else {
        multa = 1000 + (dias - 10) * 200;
    }

    return multa;
}
```

O código-fonte foi mantido sem alterações, conforme as orientações do professor.

#### 4.1.3. Grafo de fluxo de controle

O grafo de fluxo de controle representa as possíveis transferências de controle entre as instruções e os blocos de instruções do método.

A análise considera o fluxo interno do método, sem expandir os métodos auxiliares chamados durante sua execução.

```mermaid
flowchart TD
    N1(["1 - Entrada"]) --> N2["2 - exigirTipo(tipo)<br/>dias = diasAtraso"]
    N2 --> N3{"3 - Tipo é PROFESSOR?"}
    N3 -->|V| N4["4 - dias = Math.max(0, diasAtraso - 2)"]
    N3 -->|F| N5{"5 - dias <= 11?"}
    N4 --> N5
    N5 -->|V| N6["6 - multa = dias * 100"]
    N5 -->|F| N7["7 - multa = 1000 + (dias - 10) * 200"]
    N6 --> N8(["8 - return multa"])
    N7 --> N8
```

**Identificação dos nós:**

| Nó | Descrição |
|---|---|
| 1 | Entrada do método |
| 2 | Validação do tipo e inicialização dos dias |
| 3 | Verificação do tipo PROFESSOR |
| 4 | Aplicação da carência |
| 5 | Verificação do limite da tarifa simples |
| 6 | Cálculo da tarifa simples |
| 7 | Cálculo da tarifa progressiva |
| 8 | Retorno e saída do método |

**Identificação das arestas:**

| Aresta | Origem | Destino |
|---|---:|---:|
| A1 | 1 | 2 |
| A2 | 2 | 3 |
| A3 | 3 | 4 |
| A4 | 3 | 5 |
| A5 | 4 | 5 |
| A6 | 5 | 6 |
| A7 | 5 | 7 |
| A8 | 6 | 8 |
| A9 | 7 | 8 |

O grafo possui 8 nós, 9 arestas e 2 nós predicados.

#### 4.1.4. Complexidade ciclomática

**Método 1 — Número de arestas e nós**

- E = 9
- N = 8
- V(G) = E - N + 2
- V(G) = 9 - 8 + 2
- V(G) = 3

**Método 2 — Número de nós predicados**

- P = 2
- V(G) = P + 1
- V(G) = 2 + 1
- V(G) = 3

Os nós predicados correspondem às duas estruturas condicionais `if` presentes no método.

**Método 3 — Número de regiões**

O grafo possui duas regiões internas e uma região externa.

- V(G) = 2 + 1
- V(G) = 3

**Comparação dos resultados:**

| Método de cálculo | Complexidade |
|---|---:|
| Arestas e nós | 3 |
| Nós predicados | 3 |
| Número de regiões | 3 |
| JaCoCo | 3 |

Os três cálculos manuais apresentaram o mesmo resultado, coincidindo com a complexidade contabilizada pelo JaCoCo.

#### 4.1.5. Caminhos linearmente independentes

A complexidade ciclomática igual a 3 permite selecionar uma base composta por três caminhos linearmente independentes.

| Caminho | Sequência de nós | Descrição |
|---|---|---|
| C1 | 1 → 2 → 3 → 5 → 6 → 8 | Usuário não professor com tarifa simples |
| C2 | 1 → 2 → 3 → 4 → 5 → 6 → 8 | Professor com tarifa simples |
| C3 | 1 → 2 → 3 → 5 → 7 → 8 | Usuário não professor com tarifa progressiva |

O caminho C1 foi utilizado como caminho-base. O caminho C2 introduz a execução do nó 4, enquanto o caminho C3 introduz a execução do nó 7.

Também foi identificado o caminho complementar:

| Caminho | Sequência de nós | Descrição |
|---|---|---|
| C4 | 1 → 2 → 3 → 4 → 5 → 7 → 8 | Professor com tarifa progressiva |

O caminho C4 representa uma combinação adicional das decisões, mas não é necessário para compor a base de caminhos independentes.

#### 4.1.6. Associação aos testes existentes

Os testes desenvolvidos na Fase 1 já contemplam entradas capazes de percorrer os caminhos identificados.

| Caminho | Tipo de usuário | Dias de atraso | Esperado (centavos) | Obtido (centavos) | Resultado |
|---|---|---:|---:|---:|---|
| C1 | ALUNO | 10 | 1000 | 1000 | Aprovado |
| C2 | PROFESSOR | 2 | 0 | 0 | Aprovado |
| C3 | ALUNO | 12 | 1400 | 1400 | Aprovado |
| C4 | PROFESSOR | 14 | 1200 | 1400 | Falha |

Os resultados esperados foram definidos de acordo com a especificação funcional do projeto, e não com o comportamento incorreto da implementação.

#### 4.1.7. Causas dos defeitos identificados

A análise do código-fonte permitiu identificar as causas dos seguintes defeitos registrados durante a Fase 1:

| Defeito | Causa identificada |
|---|---|
| 04 — Tarifa do 11º dia | A condição `dias <= 11` inclui indevidamente o 11º dia na tarifa simples. |
| 05 — Carência do professor | A implementação subtrai dois dias, embora a especificação determine três dias de carência. |
| 06 — Teto da multa individual | O valor calculado é retornado sem aplicação do teto de 5000 centavos. |
| 07 — Dias de atraso negativos | Não existe validação que rejeite valores negativos de `diasAtraso`. |

#### 4.1.8. Cobertura inicial do método

| Métrica | Resultado |
|---|---:|
| Cobertura de instruções | 100% |
| Cobertura de ramificações | 100% |
| Linhas cobertas | 8 de 8 |
| Complexidade JaCoCo | 3 |
| Complexidade não coberta | 0 |

A cobertura inicial demonstra que os testes de caixa-preta já exercitam todas as instruções e ramificações contabilizadas pelo JaCoCo para este método.

Entretanto, testes estruturais complementares poderão ser elaborados para isolar defeitos específicos e avaliar combinações de entradas relevantes, mesmo sem aumentar o percentual de cobertura.

Nenhuma correção foi realizada no código-fonte da classe `RegrasBiblioteca`.

### 4.2. podeRenovar

#### 4.2.1. Objetivo do método

O método `podeRenovar` é responsável por determinar se um usuário pode renovar um empréstimo, considerando seu tipo, a quantidade de renovações realizadas, a existência de reservas e a situação de atraso.

A análise estrutural considera as decisões condicionais, o operador ternário e a avaliação de curto-circuito dos operadores lógicos.

#### 4.2.2. Código-fonte analisado

```java
public boolean podeRenovar(TipoUsuario tipo, int renovacoesFeitas,
                           boolean possuiReserva, boolean emAtraso) {
    exigirTipo(tipo);
    if (renovacoesFeitas < 0) {
        throw new IllegalArgumentException("renovações negativas");
    }
    int maximo = (tipo == TipoUsuario.PROFESSOR) ? 4 : 2;
    return renovacoesFeitas < maximo && !possuiReserva && !emAtraso;
}
```

O código-fonte foi mantido sem alterações, conforme as orientações do professor.

#### 4.2.3. Grafo de fluxo de controle simplificado

Na representação simplificada, são consideradas as decisões explícitas do `if` e do operador ternário. A expressão lógica de retorno é representada como um único bloco.

```mermaid
flowchart TD
    N1(["1 - Entrada"]) --> N2["2 - exigirTipo(tipo)"]
    N2 --> N3{"3 - renovacoesFeitas < 0?"}
    N3 -->|V| N4["4 - Lançar IllegalArgumentException"]
    N3 -->|F| N5{"5 - Tipo é PROFESSOR?"}
    N5 -->|V| N6["6 - maximo = 4"]
    N5 -->|F| N7["7 - maximo = 2"]
    N6 --> N8["8 - Avaliar expressão lógica e retornar"]
    N7 --> N8
    N4 --> N9(["9 - Saída"])
    N8 --> N9
```

A representação simplificada possui 9 nós, 10 arestas e 2 nós predicados.

As chamadas de métodos auxiliares são consideradas operações atômicas, sem expansão de seus fluxos internos.

#### 4.2.4. Complexidade ciclomática simplificada

**Método 1 — Arestas e nós**

- E = 10
- N = 9
- V(G) = E - N + 2
- V(G) = 10 - 9 + 2
- V(G) = 3

**Método 2 — Nós predicados**

- P = 2
- V(G) = P + 1
- V(G) = 2 + 1
- V(G) = 3

**Método 3 — Número de regiões**

- Regiões internas: 2
- Região externa: 1
- V(G) = 3

**Base de caminhos da representação simplificada:**

| Caminho | Sequência de nós | Descrição |
|---|---|---|
| S1 | 1 → 2 → 3 → 5 → 7 → 8 → 9 | Usuário não professor com quantidade válida |
| S2 | 1 → 2 → 3 → 4 → 9 | Quantidade negativa de renovações |
| S3 | 1 → 2 → 3 → 5 → 6 → 8 → 9 | Professor com quantidade válida |

Esses caminhos representam uma base da abstração simplificada, sem distinguir individualmente as condições da expressão lógica de retorno.

#### 4.2.5. Grafo de fluxo de controle detalhado

A expressão lógica de retorno utiliza o operador `&&`, que em Java realiza avaliação de curto-circuito.

Quando uma condição é falsa, as condições seguintes não precisam ser avaliadas.

A representação detalhada considera cada condição individualmente, permitindo analisar as ramificações produzidas durante a execução.

```mermaid
flowchart TD
    N1(["1 - Entrada"]) --> N2["2 - exigirTipo(tipo)"]
    N2 --> N3{"3 - renovacoesFeitas < 0?"}
    N3 -->|V| N4["4 - Lançar IllegalArgumentException"]
    N3 -->|F| N5{"5 - Tipo é PROFESSOR?"}
    N5 -->|V| N6["6 - maximo = 4"]
    N5 -->|F| N7["7 - maximo = 2"]
    N6 --> N8{"8 - renovacoesFeitas < maximo?"}
    N7 --> N8
    N8 -->|V| N9{"9 - !possuiReserva?"}
    N8 -->|F| N12["12 - return false"]
    N9 -->|V| N10{"10 - !emAtraso?"}
    N9 -->|F| N12
    N10 -->|V| N11["11 - return true"]
    N10 -->|F| N12
    N4 --> N13(["13 - Saída"])
    N11 --> N13
    N12 --> N13
```

**Identificação dos nós:**

| Nó | Descrição |
|---|---|
| 1 | Entrada do método |
| 2 | Validação do tipo de usuário |
| 3 | Verificação de quantidade negativa |
| 4 | Lançamento de exceção |
| 5 | Verificação do tipo PROFESSOR |
| 6 | Atribuição do máximo de quatro renovações |
| 7 | Atribuição do máximo de duas renovações |
| 8 | Verificação do limite de renovações |
| 9 | Verificação da ausência de reserva |
| 10 | Verificação da ausência de atraso |
| 11 | Retorno verdadeiro |
| 12 | Retorno falso |
| 13 | Saída do método |

**Identificação das arestas:**

| Aresta | Origem | Destino |
|---|---:|---:|
| A1 | 1 | 2 |
| A2 | 2 | 3 |
| A3 | 3 | 4 |
| A4 | 3 | 5 |
| A5 | 5 | 6 |
| A6 | 5 | 7 |
| A7 | 6 | 8 |
| A8 | 7 | 8 |
| A9 | 8 | 9 |
| A10 | 8 | 12 |
| A11 | 9 | 10 |
| A12 | 9 | 12 |
| A13 | 10 | 11 |
| A14 | 10 | 12 |
| A15 | 4 | 13 |
| A16 | 11 | 13 |
| A17 | 12 | 13 |

O grafo detalhado possui 13 nós, 17 arestas e 5 nós predicados.

#### 4.2.6. Complexidade ciclomática detalhada

**Método 1 — Arestas e nós**

- E = 17
- N = 13
- V(G) = E - N + 2
- V(G) = 17 - 13 + 2
- V(G) = 6

**Método 2 — Nós predicados**

- P = 5
- V(G) = P + 1
- V(G) = 5 + 1
- V(G) = 6

**Método 3 — Número de regiões**

- Regiões internas: 5
- Região externa: 1
- V(G) = 6

**Comparação dos resultados:**

| Método de cálculo | Simplificado | Detalhado |
|---|---:|---:|
| Arestas e nós | 3 | 6 |
| Nós predicados | 3 | 6 |
| Número de regiões | 3 | 6 |
| JaCoCo | — | 6 |

A diferença entre as representações ocorre porque o grafo simplificado mantém a expressão lógica de retorno como um único bloco, enquanto o grafo detalhado considera as decisões individuais decorrentes da avaliação de curto-circuito.

O resultado do grafo detalhado coincide com a complexidade contabilizada pelo JaCoCo.

#### 4.2.7. Caminhos linearmente independentes

Considerando o grafo detalhado, a complexidade ciclomática igual a 6 permite selecionar uma base composta por seis caminhos linearmente independentes.

| Caminho | Sequência de nós | Descrição |
|---|---|---|
| C1 | 1 → 2 → 3 → 5 → 7 → 8 → 9 → 10 → 11 → 13 | Usuário não professor autorizado a renovar |
| C2 | 1 → 2 → 3 → 4 → 13 | Quantidade negativa de renovações |
| C3 | 1 → 2 → 3 → 5 → 6 → 8 → 9 → 10 → 11 → 13 | Professor autorizado a renovar |
| C4 | 1 → 2 → 3 → 5 → 7 → 8 → 12 → 13 | Limite de renovações atingido |
| C5 | 1 → 2 → 3 → 5 → 7 → 8 → 9 → 12 → 13 | Renovação impedida por reserva |
| C6 | 1 → 2 → 3 → 5 → 7 → 8 → 9 → 10 → 12 → 13 | Renovação impedida por atraso |

O caminho C1 foi utilizado como caminho-base.

Os demais caminhos introduzem arestas ainda não percorridas:

- C2: lançamento de exceção por quantidade negativa.
- C3: atribuição do limite específico para professores.
- C4: bloqueio pelo limite de renovações.
- C5: bloqueio pela existência de reserva.
- C6: bloqueio pela existência de atraso.

#### 4.2.8. Associação aos testes existentes

Os testes desenvolvidos na Fase 1 já contemplam entradas capazes de percorrer os seis caminhos independentes identificados.

| Caminho | Tipo | Renovações | Reserva | Atraso | Esperado | Obtido |
|---|---|---:|---|---|---|---|
| C1 | ALUNO | 0 | false | false | true | true |
| C2 | ALUNO | -1 | false | false | Exceção | Exceção |
| C3 | PROFESSOR | 0 | false | false | true | true |
| C4 | ALUNO | 2 | false | false | false | false |
| C5 | ALUNO | 0 | true | false | false | false |
| C6 | ALUNO | 0 | false | true | false | false |

**Métodos de teste correspondentes:**

| Caminho | Método de teste |
|---|---|
| C1 | `renovarAlunoSemRenovacoesDevePermitir` |
| C2 | `renovarComQuantidadeNegativaDeveLancarExcecao` |
| C3 | `renovarProfessorSemRenovacoesDevePermitir` |
| C4 | `renovarAlunoComDuasRenovacoesDeveBloquear` |
| C5 | `renovarAlunoComReservaDeveBloquear` |
| C6 | `renovarAlunoEmAtrasoDeveBloquear` |

Os três testes com falha identificados na Fase 1 também podem ser associados aos caminhos do grafo.

| Teste | Caminho | Esperado | Obtido |
|---|---|---|---|
| Professor com três renovações | C3 | false | true |
| Visitante sem renovações | C1 | false | true |
| Visitante com uma renovação | C1 | false | true |

Isso demonstra que diferentes entradas podem percorrer o mesmo caminho estrutural e apresentar resultados funcionalmente corretos ou incorretos.

#### 4.2.9. Causas dos defeitos identificados

A análise do código-fonte permitiu identificar as causas dos defeitos registrados durante a Fase 1.

| Defeito | Causa identificada |
|---|---|
| 12 — Limite incorreto para professores | O operador ternário atribui o máximo de quatro renovações aos professores, embora a especificação determine três. |
| 13 — Renovação indevida para visitantes | O operador ternário atribui o máximo de duas renovações a todos os usuários que não são professores, incluindo visitantes, que não deveriam possuir direito à renovação. |

As condições relacionadas à existência de reserva e atraso funcionaram corretamente nos casos avaliados durante a Fase 1.

#### 4.2.10. Cobertura inicial do método

| Métrica | Resultado |
|---|---:|
| Cobertura de instruções | 100% |
| Cobertura de ramificações | 100% |
| Linhas cobertas | 5 de 5 |
| Complexidade JaCoCo | 6 |
| Complexidade não coberta | 0 |

Na Fase 1, foram executados 23 testes específicos para o método `podeRenovar`, dos quais 20 foram aprovados e 3 apresentaram falhas.

A cobertura integral das instruções e ramificações demonstra que todas as decisões contabilizadas pelo JaCoCo foram exercitadas.

Entretanto, a cobertura estrutural não garante a correção funcional do método, conforme demonstrado pelos defeitos relacionados aos limites de renovação de professores e visitantes.

Testes complementares serão elaborados para explorar outras combinações das condições e os valores-limite identificados durante a análise estrutural.

Nenhuma alteração foi realizada no código-fonte da classe `RegrasBiblioteca`.

### 4.3. multaTotalCentavos

#### 4.3.1. Objetivo do método

O método `multaTotalCentavos` é responsável por calcular a soma das multas associadas aos empréstimos de um usuário, considerando os dias de atraso de cada empréstimo e o teto máximo de 10000 centavos para a multa total.

A análise estrutural considera as decisões condicionais, a estrutura de repetição, os limites do vetor, a acumulação dos valores e a aplicação do teto total.

#### 4.3.2. Código-fonte analisado

```java
public int multaTotalCentavos(TipoUsuario tipo, int[] diasAtrasoPorEmprestimo) {
    exigirTipo(tipo);
    if (diasAtrasoPorEmprestimo == null) {
        throw new IllegalArgumentException("lista de atrasos obrigatória");
    }
    int total = 0;
    for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++) {
        total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);
    }
    if (total > TETO_MULTA_TOTAL_CENTAVOS) {
        total = TETO_MULTA_CENTAVOS;
    }
    return total;
}
```

O código-fonte foi mantido conforme disponibilizado pelo professor.

#### 4.3.3. Grafo de fluxo de controle

O grafo representa os blocos de execução, as decisões condicionais e a estrutura de repetição presentes no método.

As chamadas aos métodos `exigirTipo` e `multaCentavos` são consideradas operações atômicas nesta análise intraprocedural.

Foi utilizado um nó de saída comum para representar tanto o encerramento excepcional explícito quanto o retorno normal.

```mermaid
flowchart TD
    N1(["1 - Entrada"]) --> N2["2 - exigirTipo(tipo)"]
    N2 --> N3{"3 - Vetor é nulo?"}
    N3 -->|V| N4["4 - Lança IllegalArgumentException"]
    N3 -->|F| N5["5 - total = 0; i = 1"]
    N5 --> N6{"6 - i < tamanho do vetor?"}
    N6 -->|V| N7["7 - Acumula multaCentavos; i++"]
    N7 --> N6
    N6 -->|F| N8{"8 - total > 10000?"}
    N8 -->|V| N9["9 - total = 5000"]
    N8 -->|F| N10["10 - return total"]
    N9 --> N10
    N4 --> N11(["11 - Saída"])
    N10 --> N11
```

#### 4.3.4. Identificação dos nós

| Nó | Descrição |
|---|---|
| N1 | Entrada do método |
| N2 | Validação do tipo de usuário |
| N3 | Verificação de vetor nulo |
| N4 | Lançamento de IllegalArgumentException |
| N5 | Inicialização do acumulador e do índice |
| N6 | Verificação da condição de repetição |
| N7 | Acumulação da multa individual e incremento do índice |
| N8 | Verificação do teto total |
| N9 | Atribuição do teto individual ao total |
| N10 | Retorno do valor acumulado |
| N11 | Saída comum do método |

Os nós N3, N6 e N8 representam os três pontos de decisão.

O retorno do nó N7 ao nó N6 representa a estrutura de repetição.

#### 4.3.5. Complexidade ciclomática

A complexidade ciclomática pode ser calculada utilizando três abordagens.

**Método 1 - Quantidade de arestas e nós**

O grafo apresenta:

- Número de nós (N): 11.
- Número de arestas (E): 13.
- Número de componentes conexos: 1.

Aplicando a fórmula:

V(G) = E - N + 2

V(G) = 13 - 11 + 2

V(G) = 4

**Método 2 - Número de predicados**

O método apresenta três decisões:

1. Verificação de vetor nulo.
2. Condição de continuidade do laço for.
3. Verificação do teto total.

Aplicando a fórmula:

V(G) = P + 1

V(G) = 3 + 1

V(G) = 4

**Método 3 - Número de regiões**

O grafo apresenta três regiões internas e uma região externa.

V(G) = 3 + 1

V(G) = 4

**Resultado final**

A complexidade ciclomática do método `multaTotalCentavos` é igual a 4.

Esse resultado indica a existência de uma base formada por quatro caminhos linearmente independentes.

O valor calculado manualmente coincide com o valor apresentado pelo JaCoCo.

#### 4.3.6. Caminhos linearmente independentes

Foram selecionados quatro caminhos linearmente independentes.

**Caminho C1 - Vetor nulo**

Sequência:

N1 → N2 → N3 → N4 → N11

Descrição:

- O tipo de usuário é válido.
- O vetor de atrasos é nulo.
- A condição do nó N3 é verdadeira.
- O método lança IllegalArgumentException.

Exemplo de entrada:

`(ALUNO, null)`

Resultado esperado: IllegalArgumentException.

**Caminho C2 - Nenhuma iteração**

Sequência:

N1 → N2 → N3 → N5 → N6 → N8 → N10 → N11

Descrição:

- O vetor não é nulo.
- A condição do laço é falsa na primeira avaliação.
- Nenhuma multa individual é acumulada.
- O total permanece igual a zero.
- O método retorna zero.

Exemplo de entrada:

`(ALUNO, [])`

Resultado esperado: 0.

**Caminho C3 - Uma iteração sem ultrapassar o teto**

Sequência:

N1 → N2 → N3 → N5 → N6 → N7 → N6 → N8 → N10 → N11

Descrição:

- O vetor não é nulo.
- O laço executa uma iteração.
- Uma multa individual é acumulada.
- O total não ultrapassa 10000 centavos.
- O método retorna o valor acumulado.

Exemplo de entrada:

`(VISITANTE, [5, 11])`

Resultado esperado: 1700 centavos.

Resultado obtido: 1100 centavos.

**Caminho C4 - Repetição com aplicação do teto**

Sequência:

N1 → N2 → N3 → N5 → N6 → N7 → N6 → N8 → N9 → N10 → N11

Descrição:

- O vetor não é nulo.
- O laço executa uma iteração neste exemplo.
- O valor acumulado ultrapassa 10000 centavos.
- A condição do nó N8 é verdadeira.
- O método atribui incorretamente o teto individual ao total.
- O método retorna 5000 centavos.

Exemplo de entrada:

`(ALUNO, [100, 100])`

Resultado esperado: 10000 centavos.

Resultado obtido: 5000 centavos.

#### 4.3.7. Justificativa da independência dos caminhos

| Caminho | Contribuição estrutural |
|---|---|
| C1 | Introduz a saída excepcional por vetor nulo |
| C2 | Introduz o fluxo normal sem execução do laço |
| C3 | Introduz a execução do corpo do laço e a aresta de retorno |
| C4 | Introduz o ramo verdadeiro da verificação do teto total |

Cada caminho acrescenta pelo menos uma aresta que não foi percorrida pelos caminhos anteriores.

Portanto, os quatro caminhos constituem uma base de caminhos linearmente independentes, compatível com a complexidade ciclomática calculada.

A existência de quatro caminhos independentes não significa que existam apenas quatro sequências possíveis de execução. A estrutura de repetição permite diferentes quantidades de iterações.

#### 4.3.8. Associação com os testes da Fase 1

Os caminhos identificados foram associados aos testes existentes da Fase 1.

| Caminho | Método de teste | Entrada | Esperado | Obtido | Situação |
|---|---|---|---|---|---|
| C1 | multaTotalArrayNuloDeveLancarExcecao | ALUNO, null | IllegalArgumentException | IllegalArgumentException | Aprovado |
| C2 | multaTotalArrayVazioDeveSerZero | ALUNO, [] | 0 | 0 | Aprovado |
| C3 | multaTotalVisitanteComDoisEmprestimos | VISITANTE, [5, 11] | 1700 | 1100 | Falhou |
| C4 | multaTotalDoisEmprestimosComAtrasoExtremo | ALUNO, [100, 100] | 10000 | 5000 | Falhou |

Os resultados demonstram que os quatro caminhos selecionados já são exercitados por testes da Fase 1.

Entretanto, a análise estrutural permite selecionar novos casos capazes de isolar as causas dos defeitos.

#### 4.3.9. Análise da estrutura de repetição

O laço presente na implementação é:

```java
for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++) {
    total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);
}
```

Em Java, os índices de um vetor começam em zero.

Como o índice é inicializado com o valor 1, o primeiro elemento nunca é processado.

| Tamanho do vetor | Iterações esperadas | Iterações realizadas |
|---|---|---|
| 0 | 0 | 0 |
| 1 | 1 | 0 |
| 2 | 2 | 1 |
| 3 | 3 | 2 |
| 4 | 4 | 3 |
| n, com n maior que zero | n | n - 1 |

Esse comportamento caracteriza um erro de fronteira, também conhecido como off-by-one.

Quando o primeiro elemento possui multa igual a zero, o defeito pode ser mascarado, pois ignorar esse elemento não altera o resultado da soma.

#### 4.3.10. Análise das causas dos defeitos

**Defeito 14 - Multa total de um único empréstimo retorna zero**

Trecho responsável:

```java
for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++)
```

Quando o vetor possui apenas um elemento, o índice inicial é igual ao tamanho do vetor.

Consequentemente, nenhuma iteração é executada e o método retorna zero, independentemente do valor da multa correspondente ao único empréstimo.

**Defeito 15 - Soma incorreta das multas**

O índice inicial incorreto também faz com que o primeiro empréstimo seja ignorado em vetores com múltiplos elementos.

Além disso, os defeitos existentes em `multaCentavos` podem afetar os valores individuais utilizados na soma.

Os defeitos 14 e 15 possuem uma causa estrutural em comum: a inicialização incorreta do índice do laço.

**Defeito 16 - Cálculo incorreto da multa total de professores**

Trecho relacionado:

```java
total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);
```

O método utiliza `multaCentavos` para calcular cada multa individual.

Como esse método desconta dois dias de carência em vez de três para professores, seus resultados incorretos são propagados para a multa total.

A exclusão do primeiro elemento também pode interferir no resultado.

Portanto, esse defeito está relacionado tanto à estrutura de repetição quanto à dependência de outro método defeituoso.

**Defeito 17 - Aplicação incorreta do teto total**

Trecho responsável:

```java
if (total > TETO_MULTA_TOTAL_CENTAVOS) {
    total = TETO_MULTA_CENTAVOS;
}
```

A condição utiliza corretamente a constante correspondente ao teto total de 10000 centavos.

Entretanto, quando o limite é ultrapassado, a implementação atribui a constante `TETO_MULTA_CENTAVOS`, cujo valor é 5000 centavos.

Dessa forma, o método aplica o teto individual no lugar do teto total.

A exclusão do primeiro elemento também pode impedir que a condição seja alcançada em situações nas quais a soma correta deveria atingir ou ultrapassar o teto.

**Defeito 18 - Ausência de validação de elementos negativos**

O método verifica se o vetor é nulo, mas não valida explicitamente se seus elementos são negativos.

Além disso, `multaCentavos` não rejeita corretamente valores negativos.

Existem duas situações relevantes:

- Um elemento negativo na posição zero é ignorado pelo laço.
- Um elemento negativo nas demais posições é encaminhado ao método `multaCentavos`, que não lança a exceção esperada.

Assim, a validação exigida pela especificação não é realizada corretamente.

#### 4.3.11. Mascaramento de defeitos

A análise estrutural permite identificar situações em que um teste pode ser aprovado mesmo quando existem defeitos na implementação.

Considere o seguinte caso:

`(ALUNO, [30, 30, 30])`

De acordo com a especificação:

- Primeira multa: 5000 centavos.
- Segunda multa: 5000 centavos.
- Terceira multa: 5000 centavos.
- Soma antes do teto: 15000 centavos.
- Resultado esperado após o teto: 10000 centavos.

Na implementação:

- O primeiro elemento é ignorado.
- A segunda multa é acumulada: 5000 centavos.
- A terceira multa é acumulada: 5000 centavos.
- Total acumulado: 10000 centavos.
- A condição `total > 10000` é falsa.
- Resultado obtido: 10000 centavos.

O teste é aprovado, mas o resultado correto ocorre apesar dos defeitos presentes na implementação.

Esse exemplo demonstra que a aprovação de um teste não garante a ausência de defeitos.

#### 4.3.12. Estratégia para os testes complementares

A análise estrutural identificou oportunidades para a elaboração de novos testes:

- Vetores com diferentes quantidades de elementos.
- Vetores cujo primeiro elemento possui multa diferente de zero.
- Vetores cujo primeiro elemento possui multa igual a zero.
- Elementos negativos em diferentes posições.
- Valores acumulados imediatamente abaixo, exatamente no limite e acima do teto total.
- Situações que isolam o uso incorreto da constante de teto.
- Situações que evidenciam a propagação dos defeitos de `multaCentavos`.

Os novos testes serão implementados e documentados na seção 5.3.

#### 4.3.13. Cobertura estrutural inicial

O relatório inicial do JaCoCo apresentou os seguintes resultados para o método:

| Indicador | Resultado |
|---|---|
| Cobertura de instruções | 100% |
| Cobertura de ramificações | 100% |
| Linhas cobertas | 9 de 9 |
| Complexidade ciclomática | 4 |
| Complexidade não coberta | 0 |

A cobertura inicial demonstra que os testes existentes exercitam todas as instruções e ramificações do método.

Entretanto, a cobertura de ramificações não garante a execução de todas as combinações possíveis de valores e quantidades de iterações.

Os defeitos identificados demonstram que a cobertura estrutural deve ser utilizada em conjunto com testes de valores-limite, validação de entradas e verificação dos resultados esperados.

#### 4.3.14. Conclusão

O método `multaTotalCentavos` possui complexidade ciclomática igual a 4, com quatro caminhos linearmente independentes selecionados.

A análise do código-fonte permitiu identificar causas estruturais associadas aos defeitos registrados durante a Fase 1, especialmente:

- Inicialização incorreta do índice do laço.
- Exclusão do primeiro elemento do vetor.
- Aplicação incorreta do teto total.
- Ausência de validação dos elementos negativos.
- Propagação dos defeitos do método `multaCentavos`.

Embora a cobertura estrutural inicial seja de 100%, os testes complementares são relevantes para isolar defeitos, explorar diferentes quantidades de iterações e reduzir situações de mascaramento.

Nenhuma alteração foi realizada no código-fonte original de `RegrasBiblioteca`.

## 5. Testes estruturais complementares

### 5.1. Testes complementares de multaCentavos

#### 5.1.1. Objetivo

Os testes complementares de caixa-branca foram elaborados a partir da análise estrutural do método `multaCentavos`, considerando seu grafo de fluxo de controle, seus caminhos de execução e as causas dos defeitos identificados.

Embora os testes da Fase 1 já apresentem cobertura integral das instruções e ramificações do método, novos casos foram selecionados para explorar comportamentos específicos da implementação, isolar defeitos e complementar as evidências existentes.

Os testes foram implementados na classe `RegrasBibliotecaCaixaBrancaTest.java`, preservando os testes desenvolvidos durante a Fase 1.

#### 5.1.2. Casos de teste complementares

| ID | Caminho | Tipo de usuário | Dias de atraso | Resultado esperado | Resultado obtido | Situação |
|---|---|---|---:|---|---|---|
| CB01 | C2 | PROFESSOR | -1 | IllegalArgumentException | Nenhuma exceção | Falha |
| CB02 | C1 | VISITANTE | -1 | IllegalArgumentException | Nenhuma exceção | Falha |
| CB03 | C2 | PROFESSOR | 12 | 900 | 1000 | Falha |
| CB04 | C4 | PROFESSOR | 32 | 4800 | 5000 | Falha |
| CB05 | C3 | VISITANTE | 31 | 5000 | 5200 | Falha |
| CB06 | C3 | VISITANTE | 12 | 1400 | 1400 | Aprovado |

Os valores monetários são expressos em centavos.

#### 5.1.3. Justificativa dos casos de teste

**CB01 — Professor com atraso negativo**

Verifica a ausência de validação de dias negativos no caminho destinado aos professores. A utilização de `Math.max(0, diasAtraso - 2)` mascara a entrada inválida, permitindo que o método termine normalmente. Relacionado ao Defeito 07.

**CB02 — Visitante com atraso negativo**

Verifica a ausência de validação de dias negativos no caminho que não aplica carência. A análise do código indica que o valor negativo é utilizado diretamente no cálculo da multa. Relacionado ao Defeito 07.

**CB03 — Professor com 12 dias de atraso**

Isola o defeito da carência incorreta, mantendo tanto o cálculo esperado quanto o cálculo realizado pela implementação dentro da tarifa simples. A especificação determina três dias de carência, enquanto o código aplica apenas dois. Relacionado ao Defeito 05.

**CB04 — Professor com 32 dias de atraso**

Verifica o efeito da carência incorreta próximo ao teto individual da multa. A implementação alcança 5000 centavos um dia antes do previsto pela especificação. Relacionado ao Defeito 05.

**CB05 — Visitante com 31 dias de atraso**

Verifica a ausência de aplicação do teto individual de 5000 centavos para visitantes. O método retorna 5200 centavos, ultrapassando o limite especificado. Relacionado ao Defeito 06.

**CB06 — Visitante com 12 dias de atraso**

Verifica a aplicação da tarifa progressiva após a fronteira defeituosa do 11º dia. O resultado obtido corresponde ao comportamento esperado, demonstrando que a fórmula progressiva funciona corretamente para essa entrada.

#### 5.1.4. Execução dos testes

Comando utilizado:

```powershell
mvn "-Dtest=RegrasBibliotecaCaixaBrancaTest" test
```

Resultado obtido em 28/11/2026:

```text
Tests run: 6, Failures: 5, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Indicador | Quantidade |
|---|---:|
| Testes executados | 6 |
| Testes aprovados | 1 |
| Falhas | 5 |
| Erros | 0 |
| Testes ignorados | 0 |

Os resultados obtidos coincidiram com as previsões realizadas durante a análise estrutural.

O Maven apresentou `BUILD SUCCESS` devido à configuração `testFailureIgnore`, que permite a continuidade do build mesmo quando existem falhas nos testes.

**Execução da suíte completa após a inclusão dos testes complementares**

Comando utilizado:

```powershell
mvn clean test
```

Resultado obtido em 28/11/2026:

```text
Tests run: 112, Failures: 46, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Indicador | Antes | Depois |
|---|---:|---:|
| Testes executados | 106 | 112 |
| Testes aprovados | 65 | 66 |
| Falhas | 41 | 46 |
| Erros | 0 | 0 |
| Testes ignorados | 0 | 0 |

A inclusão dos seis testes complementares não alterou os resultados dos testes da Fase 1. Foram acrescentados um teste aprovado e cinco testes que evidenciam manifestações dos defeitos existentes.

O relatório do JaCoCo foi gerado normalmente após a execução da suíte completa.

#### 5.1.5. Conclusão

Os testes complementares reforçaram as evidências dos defeitos identificados na Fase 1, especialmente aqueles relacionados à carência dos professores, à ausência de validação de entradas negativas e à ausência de aplicação do teto individual da multa.

A análise demonstra que atingir 100% de cobertura de instruções e ramificações não garante a ausência de defeitos nem a correção funcional do método.

Os resultados esperados permaneceram fundamentados na especificação do projeto.

Nenhuma alteração foi realizada no código-fonte da classe `RegrasBiblioteca`.

### 5.2. Testes complementares de podeRenovar

#### 5.2.1. Objetivo

Os testes complementares do método `podeRenovar` foram elaborados a partir da análise do código-fonte, do grafo de fluxo de controle e dos caminhos identificados na seção 4.2.

O objetivo é complementar os testes da Fase 1, explorando os limites encontrados na implementação, a validação de entradas negativas e o mascaramento de defeitos pelas condições de reserva e atraso.

Os resultados esperados foram definidos com base na especificação do projeto, e não no comportamento incorreto da implementação.

#### 5.2.2. Estratégia de seleção dos testes

A análise estrutural identificou os seguintes pontos relevantes:

- O limite implementado para professores é de quatro renovações, enquanto a especificação estabelece três.
- Visitantes recebem o mesmo limite de renovações dos alunos, embora não devam realizar nenhuma renovação.
- Quantidades negativas são verificadas antes da definição do limite de renovações.
- As condições de reserva e atraso podem mascarar os defeitos relacionados aos limites.
- Os operadores lógicos utilizam avaliação de curto-circuito.

Com base nesses pontos, foram elaborados sete testes complementares, identificados de CB07 a CB13.

#### 5.2.3. Casos de teste complementares

Os parâmetros apresentados na tabela seguem a ordem:

`(tipo, renovacoesFeitas, possuiReserva, emAtraso)`

| ID | Entrada | Caminho associado | Resultado esperado | Resultado obtido | Situação |
|---|---|---|---|---|---|
| CB07 | PROFESSOR, 4, false, false | Complementar a C4 | false | false | Aprovado |
| CB08 | PROFESSOR, 5, false, false | Complementar a C4 | false | false | Aprovado |
| CB09 | VISITANTE, 2, false, false | C4 | false | false | Aprovado |
| CB10 | PROFESSOR, -1, false, false | C2 | IllegalArgumentException | IllegalArgumentException | Aprovado |
| CB11 | PROFESSOR, 3, false, true | Complementar a C6 | false | false | Aprovado |
| CB12 | VISITANTE, 1, true, false | C5 | false | false | Aprovado |
| CB13 | VISITANTE, 1, false, true | C6 | false | false | Aprovado |

#### 5.2.4. Associação com os métodos de teste

| ID | Método de teste |
|---|---|
| CB07 | `cbRenovarProfessorComQuatroRenovacoesDeveBloquear` |
| CB08 | `cbRenovarProfessorComCincoRenovacoesDeveBloquear` |
| CB09 | `cbRenovarVisitanteComDuasRenovacoesDeveBloquear` |
| CB10 | `cbRenovarProfessorComQuantidadeNegativaDeveLancarExcecao` |
| CB11 | `cbRenovarProfessorNoLimiteEmAtrasoDeveBloquear` |
| CB12 | `cbRenovarVisitanteComUmaRenovacaoEReservaDeveBloquear` |
| CB13 | `cbRenovarVisitanteComUmaRenovacaoEAtrasoDeveBloquear` |

Os testes foram implementados no arquivo:

`src/test/java/br/edu/biblioteca/RegrasBibliotecaCaixaBrancaTest.java`

#### 5.2.5. Justificativa dos testes

**CB07 - Professor com quatro renovações**

Verifica o comportamento na fronteira do limite presente na implementação. Embora o limite implementado seja incorreto, o bloqueio após quatro renovações também é compatível com a especificação.

**CB08 - Professor com cinco renovações**

Verifica o comportamento acima do limite implementado. O teste confirma que o método bloqueia quantidades superiores a quatro renovações.

**CB09 - Visitante com duas renovações**

Verifica a fronteira do limite indevidamente atribuído aos visitantes. O resultado é correto para essa entrada, embora a implementação permita incorretamente renovações quando a quantidade é zero ou um.

**CB10 - Professor com quantidade negativa**

Verifica se a validação de entradas negativas ocorre independentemente do tipo de usuário. A exceção esperada é lançada corretamente.

**CB11 - Professor com três renovações e atraso**

Verifica o mascaramento do defeito relacionado ao limite de renovações dos professores. Apesar de a implementação permitir incorretamente uma renovação quando o professor já realizou três, a condição de atraso impede a renovação.

**CB12 - Visitante com uma renovação e reserva**

Verifica o mascaramento da permissão indevida de renovação para visitantes. A existência de uma reserva impede a renovação, produzindo o resultado esperado.

**CB13 - Visitante com uma renovação e atraso**

Verifica o mascaramento da permissão indevida de renovação pela condição de atraso. O método retorna false, apesar de o limite atribuído ao visitante estar incorreto.

#### 5.2.6. Execução dos testes complementares

Para executar exclusivamente os testes complementares de `podeRenovar`, foi utilizado o comando:

```powershell
mvn "-Dtest=RegrasBibliotecaCaixaBrancaTest#cbRenovar*" test
```

Resultado obtido:

```text
Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Indicador | Quantidade |
|---|---:|
| Testes executados | 7 |
| Testes aprovados | 7 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |

Todos os sete testes complementares foram aprovados.

#### 5.2.7. Execução de todos os testes de caixa-branca

Após a execução individual, foram executados todos os testes complementares desenvolvidos até esta etapa:

```powershell
mvn "-Dtest=RegrasBibliotecaCaixaBrancaTest" test
```

Resultado obtido:

```text
Tests run: 13, Failures: 5, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Método | Testes executados | Aprovados | Falhas |
|---|---:|---:|---:|
| multaCentavos | 6 | 1 | 5 |
| podeRenovar | 7 | 7 | 0 |
| Total | 13 | 8 | 5 |

As cinco falhas correspondem aos testes complementares de `multaCentavos`, documentados na seção 5.1.

#### 5.2.8. Execução da suíte completa

Para verificar a integração dos novos testes com os testes anteriores, foi executado:

```powershell
mvn clean test
```

Resultado obtido:

```text
Tests run: 119, Failures: 46, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Classe de testes | Executados | Aprovados | Falhas |
|---|---:|---:|---:|
| ExemploTest | 1 | 1 | 0 |
| RegrasBibliotecaTest | 105 | 64 | 41 |
| RegrasBibliotecaCaixaBrancaTest | 13 | 8 | 5 |
| Total | 119 | 73 | 46 |

O resultado BUILD SUCCESS ocorre porque o Maven Surefire está configurado para não interromper a construção do projeto em caso de falhas de asserção.

#### 5.2.9. Comparação com os resultados anteriores

| Indicador | Cobertura inicial | Após multaCentavos | Após podeRenovar |
|---|---:|---:|---:|
| Testes executados | 106 | 112 | 119 |
| Testes aprovados | 65 | 66 | 73 |
| Falhas | 41 | 46 | 46 |
| Erros | 0 | 0 | 0 |
| Testes ignorados | 0 | 0 | 0 |

A inclusão dos sete testes complementares aumentou a quantidade de casos executados sem acrescentar novas falhas.

#### 5.2.10. Relação com os defeitos da Fase 1

Os testes complementares auxiliam na caracterização dos seguintes defeitos:

| Defeito | Descrição | Testes relacionados |
|---|---|---|
| Defeito 12 | Limite incorreto de renovações para professores | CB07, CB08 e CB11 |
| Defeito 13 | Permissão indevida de renovações para visitantes | CB09, CB12 e CB13 |

Os testes aprovados não eliminam os defeitos anteriormente identificados.

Os testes da Fase 1 continuam apresentando falhas quando professores tentam renovar após três renovações e quando visitantes tentam renovar sem reserva ou atraso, tendo realizado zero ou uma renovação.

Os testes complementares permitem compreender em quais condições esses defeitos se manifestam e em quais condições são mascarados.

#### 5.2.11. Conclusão

A análise estrutural do método `podeRenovar` permitiu identificar entradas complementares relacionadas aos limites de renovação, à validação de valores negativos e à avaliação de curto-circuito.

Os sete testes adicionais foram aprovados, confirmando as previsões realizadas durante a análise do código-fonte.

Embora não tenham sido identificadas novas falhas de asserção, os testes contribuíram para a compreensão dos defeitos existentes e para o fortalecimento da suíte de testes.

A cobertura inicial do método já era de 100% de instruções e ramificações. Dessa forma, o objetivo dos testes complementares não foi aumentar esse percentual, mas ampliar a diversidade de entradas e caracterizar o comportamento da implementação.

O código-fonte original de `RegrasBiblioteca` foi preservado, conforme as orientações do projeto.

### 5.3. Testes complementares de multaTotalCentavos

#### 5.3.1. Objetivo dos testes

Os testes complementares do método `multaTotalCentavos` foram elaborados a partir da análise do código-fonte, do grafo de fluxo de controle, da complexidade ciclomática e dos caminhos independentes identificados na seção 4.3.

Embora os testes da Fase 1 já tenham alcançado 100% de cobertura de instruções e ramificações nesse método, foram identificadas oportunidades para investigar individualmente as causas dos defeitos e situações em que diferentes erros podem ser mascarados.

Os novos testes possuem os seguintes objetivos:

- Isolar o erro de inicialização do índice da estrutura de repetição.
- Investigar o comportamento do método quando o primeiro elemento do vetor possui multa igual a zero.
- Verificar valores imediatamente abaixo, exatamente iguais e superiores ao teto total.
- Investigar a ausência de validação de elementos negativos em diferentes posições do vetor.
- Demonstrar a propagação dos defeitos existentes em `multaCentavos`.
- Complementar os caminhos independentes com diferentes quantidades de iterações.

Os resultados esperados foram definidos de acordo com a especificação do sistema, e não com o comportamento incorreto da implementação fornecida.

#### 5.3.2. Casos de teste complementares

Todos os valores monetários apresentados estão em centavos.

| ID | Tipo de usuário | Vetor de atrasos | Caminho | Esperado | Obtido | Resultado |
|---|---|---|---|---|---|---|
| CB14 | ALUNO | [5, 0] | C3 | 500 | 0 | Falhou |
| CB15 | ALUNO | [0, 5] | C3 | 500 | 500 | Aprovado |
| CB16 | ALUNO | [0, 29, 30, 1] | Complementar a C3 | 9900 | 9900 | Aprovado |
| CB17 | ALUNO | [0, 30, 30] | Complementar a C3 | 10000 | 10000 | Aprovado |
| CB18 | ALUNO | [0, 30, 30, 1] | Complementar a C4 | 10000 | 5000 | Falhou |
| CB19 | ALUNO | [-1, 0] | C3 | IllegalArgumentException | Nenhuma exceção | Falhou |
| CB20 | ALUNO | [0, -1] | C3 | IllegalArgumentException | Nenhuma exceção | Falhou |
| CB21 | PROFESSOR | [0, 3] | C3 | 0 | 100 | Falhou |
| CB22 | ALUNO | [0, 11] | C3 | 1200 | 1100 | Falhou |
| CB23 | ALUNO | [0, 31] | C3 | 5000 | 5200 | Falhou |

Os caminhos apresentados correspondem ao fluxo executado pela implementação atual.

Os caminhos C1 e C2 não receberam novos casos específicos, pois já estavam contemplados pelos testes da Fase 1.

#### 5.3.3. Justificativa e análise dos casos de teste

**CB14 — Exclusão do primeiro elemento do vetor**

Método de teste: `cbMultaTotalPrimeiroElementoDeveSerConsiderado`.

Entrada: ALUNO, vetor [5, 0].

O resultado esperado é 500 centavos, correspondente à multa de cinco dias de atraso do primeiro empréstimo.

Entretanto, a estrutura de repetição inicia o índice em 1, ignorando o primeiro elemento do vetor.

Como o segundo elemento possui valor zero, o resultado obtido foi zero.

O teste evidencia diretamente a causa dos defeitos relacionados à exclusão do primeiro empréstimo, registrados na Fase 1.

**CB15 — Mascaramento do erro de índice**

Método de teste: `cbMultaTotalPrimeiroElementoZeroDeveSomarSegundo`.

Entrada: ALUNO, vetor [0, 5].

O resultado esperado é 500 centavos.

Como o primeiro elemento possui valor zero, sua exclusão não altera o resultado da soma.

O segundo elemento é processado corretamente, produzindo 500 centavos.

O teste foi aprovado, demonstrando que a presença de um defeito não implica necessariamente uma falha observável em todas as execuções.

A comparação entre CB14 e CB15 permite isolar o problema relacionado à posição dos elementos no vetor.

**CB16 — Valor imediatamente abaixo do teto total**

Método de teste: `cbMultaTotalImediatamenteAbaixoDoTeto`.

Entrada: ALUNO, vetor [0, 29, 30, 1].

As multas individuais esperadas são:

- 0 dias: 0 centavos.
- 29 dias: 4800 centavos.
- 30 dias: 5000 centavos.
- 1 dia: 100 centavos.

A soma corresponde a 9900 centavos.

Como o valor é inferior ao teto total de 10000 centavos, a condição responsável pela limitação não é executada.

O resultado obtido foi 9900 centavos, conforme esperado.

O primeiro elemento possui valor zero para neutralizar o efeito do erro de índice.

**CB17 — Valor exatamente igual ao teto total**

Método de teste: `cbMultaTotalExatamenteNoTetoComPrimeiroZero`.

Entrada: ALUNO, vetor [0, 30, 30].

As multas individuais correspondem a 0, 5000 e 5000 centavos.

A soma total é 10000 centavos.

Como a condição de limitação verifica se o total é estritamente superior a 10000 centavos, seu corpo não é executado.

O resultado obtido foi 10000 centavos, conforme esperado.

O teste demonstra que a implementação apresenta comportamento correto nessa fronteira quando os demais defeitos não interferem no resultado.

**CB18 — Valor superior ao teto total**

Método de teste: `cbMultaTotalAcimaDoTetoComPrimeiroZero`.

Entrada: ALUNO, vetor [0, 30, 30, 1].

As multas individuais correspondem a 0, 5000, 5000 e 100 centavos.

A soma antes da aplicação do teto é 10100 centavos.

De acordo com a especificação, o resultado deve ser limitado a 10000 centavos.

Entretanto, a implementação utiliza a constante `TETO_MULTA_CENTAVOS`, correspondente a 5000 centavos, em vez de `TETO_MULTA_TOTAL_CENTAVOS`.

O resultado obtido foi 5000 centavos.

Esse teste isola o defeito do teto total, pois o primeiro elemento possui valor zero e nenhuma multa individual ultrapassa 5000 centavos.

A comparação entre CB16, CB17 e CB18 demonstra o comportamento da implementação nas três regiões da fronteira do teto total.

**CB19 — Elemento negativo na primeira posição**

Método de teste: `cbMultaTotalNegativoNaPrimeiraPosicaoDeveLancarExcecao`.

Entrada: ALUNO, vetor [-1, 0].

A especificação determina que elementos negativos devem provocar uma `IllegalArgumentException`.

Entretanto, como o índice da repetição começa em 1, o elemento negativo da primeira posição não é processado.

Nenhuma exceção foi lançada durante a execução.

A análise do código-fonte indica que o retorno produzido é zero, embora o teste verifique exclusivamente a ocorrência da exceção.

O teste evidencia que o erro de índice também compromete a validação das entradas.

**CB20 — Elemento negativo na segunda posição**

Método de teste: `cbMultaTotalNegativoNaSegundaPosicaoDeveLancarExcecao`.

Entrada: ALUNO, vetor [0, -1].

Nesse caso, o elemento negativo está em uma posição efetivamente processada pela estrutura de repetição.

O método `multaTotalCentavos` encaminha o valor negativo para `multaCentavos`, que não realiza a validação exigida.

Nenhuma exceção foi lançada durante a execução.

A análise do código-fonte indica que o valor negativo produz uma multa de -100 centavos, embora o teste verifique exclusivamente a ocorrência da exceção.

A comparação entre CB19 e CB20 demonstra dois mecanismos distintos que permitem a aceitação de entradas inválidas: a exclusão do primeiro elemento e a ausência de validação no método chamado.

**CB21 — Propagação do defeito da carência do professor**

Método de teste: `cbMultaTotalProfessorDeveRespeitarCarencia`.

Entrada: PROFESSOR, vetor [0, 3].

De acordo com a especificação, professores possuem três dias de carência.

Portanto, o resultado esperado é zero.

Entretanto, o método `multaCentavos` desconta apenas dois dias de carência, produzindo uma multa de 100 centavos.

Esse valor é acumulado por `multaTotalCentavos`, provocando a falha observada.

O teste evidencia a propagação do defeito relacionado à carência do professor.

**CB22 — Propagação do defeito da tarifa progressiva**

Método de teste: `cbMultaTotalDeveAplicarTarifaProgressiva`.

Entrada: ALUNO, vetor [0, 11].

O resultado esperado corresponde a 1000 centavos pelos dez primeiros dias e 200 centavos pelo décimo primeiro dia, totalizando 1200 centavos.

Entretanto, a implementação de `multaCentavos` utiliza a tarifa de 100 centavos até o décimo primeiro dia.

O resultado obtido foi 1100 centavos.

O teste demonstra a propagação do defeito da transição entre as faixas de cobrança.

**CB23 — Propagação da ausência do teto individual**

Método de teste: `cbMultaTotalDeveRespeitarTetoIndividual`.

Entrada: ALUNO, vetor [0, 31].

A multa calculada antes da aplicação do teto individual corresponde a 5200 centavos.

De acordo com a especificação, a multa individual deve ser limitada a 5000 centavos.

Entretanto, `multaCentavos` não realiza essa limitação, retornando 5200 centavos.

Como esse valor é inferior ao teto total, `multaTotalCentavos` não executa sua condição de limitação.

O resultado obtido foi 5200 centavos.

O teste evidencia que o teto total não substitui a necessidade de aplicação correta do teto individual.

#### 5.3.4. Resultados da execução dos testes

Os testes foram executados em 28/11/2026, utilizando Maven, JUnit 5, Java 17 e JaCoCo.

**Execução isolada dos testes complementares de multaTotalCentavos**

```powershell
mvn "-Dtest=RegrasBibliotecaCaixaBrancaTest#cbMultaTotal*" test
```

Resultado:

```text
Tests run: 10, Failures: 7, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Indicador | Quantidade |
|---|---:|
| Testes executados | 10 |
| Testes aprovados | 3 |
| Falhas | 7 |
| Erros de execução | 0 |
| Testes ignorados | 0 |

**Execução de todos os testes complementares de caixa-branca**

```powershell
mvn "-Dtest=RegrasBibliotecaCaixaBrancaTest" test
```

Resultado:

```text
Tests run: 23, Failures: 12, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Método | Testes executados | Aprovados | Falhas |
|---|---:|---:|---:|
| multaCentavos | 6 | 1 | 5 |
| podeRenovar | 7 | 7 | 0 |
| multaTotalCentavos | 10 | 3 | 7 |
| Total | 23 | 11 | 12 |

**Execução da suíte completa**

```powershell
mvn clean test
```

Resultado:

```text
Tests run: 129, Failures: 53, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Indicador | Quantidade |
|---|---:|
| Testes executados | 129 |
| Testes aprovados | 76 |
| Falhas | 53 |
| Erros de execução | 0 |
| Testes ignorados | 0 |

A execução completa foi finalizada às 19:19:22, com tempo total de 4,472 segundos.

O relatório do JaCoCo foi gerado normalmente após a execução dos testes.

A mensagem `BUILD SUCCESS` não indica que todos os testes foram aprovados. O Maven Surefire está configurado para continuar o processo de construção mesmo quando existem falhas nas asserções dos testes.

#### 5.3.5. Evolução da suíte de testes

| Indicador | Cobertura inicial | Após multaCentavos | Após podeRenovar | Após multaTotalCentavos |
|---|---:|---:|---:|---:|
| Testes executados | 106 | 112 | 119 | 129 |
| Testes aprovados | 65 | 66 | 73 | 76 |
| Falhas | 41 | 46 | 46 | 53 |
| Erros de execução | 0 | 0 | 0 | 0 |
| Testes ignorados | 0 | 0 | 0 | 0 |

Foram adicionados 23 testes estruturais complementares aos 106 testes existentes.

Entre os novos testes, 11 foram aprovados e 12 apresentaram falhas.

O aumento da quantidade de falhas não representa uma degradação do código de produção, uma vez que a implementação fornecida pelo professor foi preservada.

Esse aumento representa a identificação de novas manifestações dos defeitos existentes e o aprimoramento da capacidade de investigação da suíte de testes.

#### 5.3.6. Conclusão dos testes complementares

Os testes complementares de `multaTotalCentavos` permitiram investigar individualmente problemas que, durante a Fase 1, poderiam se manifestar simultaneamente em um mesmo caso de teste.

A análise estrutural possibilitou neutralizar determinados defeitos por meio da escolha controlada das entradas, especialmente utilizando zero na primeira posição do vetor.

O teste CB18 confirmou isoladamente a utilização incorreta da constante responsável pelo teto total.

Os testes CB19 e CB20 demonstraram que a ausência de validação pode estar associada tanto à exclusão de elementos quanto à propagação de defeitos de métodos chamados.

Os testes CB21, CB22 e CB23 evidenciaram a dependência de `multaTotalCentavos` em relação à implementação de `multaCentavos`.

Os testes aprovados também possuem importância, pois demonstram situações em que o comportamento incorreto da implementação pode ser mascarado ou em que determinadas fronteiras são respeitadas.

Conclui-se que a cobertura estrutural, mesmo quando alcança 100%, não garante a ausência de defeitos, a execução de todos os caminhos possíveis ou a correta implementação das regras de negócio.

Nenhuma alteração corretiva foi realizada no código-fonte de produção, respeitando as orientações da atividade.

## 6. Análise das causas dos defeitos

### 6.1. Objetivo da análise

Durante a Fase 1, os defeitos foram identificados por meio de testes de caixa-preta, utilizando a especificação do sistema como referência para determinar os resultados esperados.

Com a disponibilização do código-fonte na Fase 2, tornou-se possível investigar as causas internas das falhas observadas.

A análise busca estabelecer uma relação entre:

- As regras de negócio estabelecidas na especificação.
- Os defeitos registrados no arquivo `DEFEITOS.md`.
- As instruções responsáveis pelos comportamentos incorretos.
- Os resultados dos testes de caixa-preta.
- Os resultados dos testes estruturais complementares.

A numeração dos defeitos da Fase 1 foi preservada para garantir a rastreabilidade entre as etapas do projeto.

Nenhuma alteração corretiva foi realizada na implementação fornecida pelo professor.

### 6.2. Método prazoDias

#### Defeito 01 — Prazo incorreto para visitantes

**Trecho responsável:**

```java
switch (tipo) {
    case ALUNO:
        return 14;
    case PROFESSOR:
        return 30;
    default:
        return 10;
}
```

**Causa identificada:**

O caso correspondente ao usuário VISITANTE é tratado pelo bloco `default`, que retorna 10 dias.

Entretanto, a especificação determina um prazo de sete dias para visitantes.

**Comportamento esperado:** retorno de 7 dias.

**Comportamento observado:** retorno de 10 dias.

**Classificação:** valor incorreto em uma regra de negócio.

**Impacto:** além de comprometer diretamente o método `prazoDias`, o defeito também afeta o cálculo da data de devolução.

### 6.3. Método dataDevolucao

#### Defeito 02 — Ajuste incorreto da devolução no domingo

**Trecho responsável:**

```java
LocalDate devolucao = retirada.plusDays(prazoDias(tipo));

if (retirada.getDayOfWeek() == DayOfWeek.SUNDAY) {
    devolucao = devolucao.plusDays(1);
}
```

**Causa identificada:**

A condição verifica o dia da semana da data de retirada, representada pela variável `retirada`, em vez de verificar o dia da semana da data calculada de devolução, representada pela variável `devolucao`.

A especificação determina que o ajuste seja realizado quando a devolução estiver prevista para um domingo, independentemente do dia da retirada.

**Consequências:**

- Uma devolução calculada para domingo pode não ser transferida para segunda-feira.
- Uma devolução calculada para outro dia da semana pode receber um dia adicional indevidamente quando a retirada ocorre em um domingo.

**Evidência experimental 1 — Ausência de ajuste obrigatório:**

- Tipo de usuário: PROFESSOR.
- Data de retirada: 02/10/2026, sexta-feira.
- Prazo: 30 dias.
- Data inicialmente calculada: 01/11/2026, domingo.
- Resultado esperado: 02/11/2026, segunda-feira.
- Resultado obtido: 01/11/2026, domingo.
- Teste: `devolucaoNoDomingoDeveIrParaSegunda`.
- Situação: Falha confirmada.

**Evidência experimental 2 — Ajuste indevido:**

- Tipo de usuário: PROFESSOR.
- Data de retirada: 01/11/2026, domingo.
- Prazo: 30 dias.
- Data inicialmente calculada: 01/12/2026, terça-feira.
- Resultado esperado: 01/12/2026, terça-feira.
- Resultado obtido: 02/12/2026, quarta-feira.
- Teste: `retiradaNoDomingoComDevolucaoNaTercaDeveManterData`.
- Situação: Falha confirmada.

**Classificação:** utilização de variável incorreta em uma condição.

**Observação sobre a evidência da Fase 1:**

Durante a análise estrutural, foi identificada uma inconsistência entre as datas registradas no arquivo `DEFEITOS.md` e os casos de teste originalmente utilizados para demonstrar esse defeito.

Os casos inconsistentes foram revisados e um teste complementar foi adicionado durante a Fase 2.

A execução realizada em 28/11/2026 confirmou experimentalmente as duas manifestações do defeito, validando a causa identificada por meio da análise do código-fonte.

As duas manifestações foram mantidas sob o mesmo identificador, Defeito 02, pois possuem a mesma causa interna.

Os detalhes da revisão, os casos de teste modificados e os resultados das novas execuções estão documentados na seção 6.13.

Os arquivos `PLANO-DE-TESTES.md` e `DEFEITOS.md` foram atualizados, preservando o histórico original da Fase 1 no Git.

O código-fonte de produção permaneceu inalterado.

#### Defeito 03 — Data de devolução incorreta para visitantes

**Trecho responsável:**

```java
LocalDate devolucao = retirada.plusDays(prazoDias(tipo));
```

**Causa identificada:**

O método utiliza o resultado de `prazoDias` para calcular a data de devolução.

Como `prazoDias` retorna incorretamente 10 dias para visitantes, o cálculo da devolução também utiliza um prazo incorreto.

**Exemplo:**

- Tipo de usuário: VISITANTE.
- Data de retirada: 02/11/2026.
- Resultado esperado: 09/11/2026.
- Resultado obtido: 12/11/2026.

**Classificação:** propagação de defeito de um método chamado.

**Relação com outros defeitos:** consequência direta do Defeito 01.

### 6.4. Método limiteEmprestimos

O método apresenta a seguinte implementação:

```java
public int limiteEmprestimos(TipoUsuario tipo) {
    exigirTipo(tipo);

    switch (tipo) {
        case ALUNO:
            return 3;
        case PROFESSOR:
            return 8;
        default:
            return 1;
    }
}
```

Os limites retornados correspondem aos valores estabelecidos na especificação:

| Tipo de usuário | Limite esperado | Limite implementado |
|---|---:|---:|
| ALUNO | 3 | 3 |
| PROFESSOR | 8 | 8 |
| VISITANTE | 1 | 1 |

A validação de um tipo de usuário nulo também é realizada por meio do método `exigirTipo`.

Os quatro testes da Fase 1 foram aprovados.

Não foram identificados defeitos nesse método durante as análises realizadas.

Os problemas relacionados ao limite de empréstimos estão associados à maneira como o resultado desse método é utilizado em `podeEmprestar`, e não aos valores retornados por `limiteEmprestimos`.

### 6.5. Método multaCentavos

#### Defeito 04 — Cobrança incorreta na mudança de faixa

**Trecho responsável:**

```java
if (dias <= 11) {
    multa = dias * 100;
} else {
    multa = 1000 + (dias - 10) * 200;
}
```

**Causa identificada:**

A condição utiliza o valor 11 como limite da tarifa simples.

De acordo com a especificação, a cobrança de 100 centavos deve ser aplicada somente aos dez primeiros dias cobrados.

A partir do décimo primeiro dia, a tarifa deve ser de 200 centavos por dia adicional.

**Exemplo:**

- Dias cobrados: 11.
- Resultado esperado: 1200 centavos.
- Resultado obtido: 1100 centavos.

**Classificação:** erro de fronteira em uma condição.

**Evidência complementar:** o teste CB22 demonstra que esse defeito também se propaga para `multaTotalCentavos`.

#### Defeito 05 — Carência incorreta para professores

**Trecho responsável:**

```java
if (tipo == TipoUsuario.PROFESSOR) {
    dias = Math.max(0, diasAtraso - 2);
}
```

**Causa identificada:**

A implementação desconta apenas dois dias de atraso para professores.

A especificação determina uma carência de três dias.

A classe possui a constante:

```java
public static final int CARENCIA_PROFESSOR_DIAS = 3;
```

Entretanto, essa constante não é utilizada no cálculo.

**Consequências:**

- Cobrança antecipada de multa.
- Valores superiores aos estabelecidos pela especificação.
- Alteração indevida do momento de transição entre as tarifas.

**Evidências complementares:**

| Teste | Dias de atraso | Esperado | Obtido |
|---|---:|---:|---:|
| CB03 | 12 | 900 | 1000 |
| CB04 | 32 | 4800 | 5000 |

O CB03 isola o defeito da carência na faixa de tarifa simples.

O CB04 demonstra o mesmo defeito na faixa de tarifa progressiva, sem que o valor obtido ultrapasse o teto individual.

**Classificação:** valor incorreto e ausência de utilização da constante correspondente à regra de negócio.

#### Defeito 06 — Multa ultrapassa o teto máximo

**Trecho responsável:**

```java
return multa;
```

**Causa identificada:**

Após calcular o valor da multa, o método retorna diretamente o resultado, sem aplicar o teto individual de 5000 centavos.

Embora a constante `TETO_MULTA_CENTAVOS` esteja definida na classe, ela não é utilizada nesse método.

**Evidência complementar:**

- Teste: CB05.
- Tipo de usuário: VISITANTE.
- Dias de atraso: 31.
- Resultado esperado: 5000 centavos.
- Resultado obtido: 5200 centavos.

**Classificação:** ausência de uma regra de limitação.

**Impacto:** cobrança superior ao valor máximo permitido por empréstimo.

#### Defeito 07 — Dias negativos não geram exceção

**Trecho responsável:**

```java
exigirTipo(tipo);
int dias = diasAtraso;
```

**Causa identificada:**

O método valida o tipo de usuário, mas não verifica se `diasAtraso` possui valor negativo.

Para alunos e visitantes, valores negativos podem produzir multas negativas.

Para professores, a utilização de `Math.max` pode transformar uma entrada negativa em zero, mascarando a entrada inválida.

**Evidências complementares:**

| Teste | Entrada | Esperado | Obtido |
|---|---|---|---|
| CB01 | PROFESSOR, -1 | IllegalArgumentException | Nenhuma exceção |
| CB02 | VISITANTE, -1 | IllegalArgumentException | Nenhuma exceção |

A análise estrutural indica que o CB01 produz retorno zero e o CB02 produz retorno de -100 centavos. Entretanto, os testes verificam exclusivamente a ocorrência da exceção.

**Classificação:** ausência de validação de entrada.

### 6.6. Método podeEmprestar

#### Defeito 08 — Empréstimo permitido com limite atingido

**Trecho responsável:**

```java
emprestimosAtivos <= limiteEmprestimos(tipo)
```

**Causa identificada:**

O operador `<=` permite a realização de um novo empréstimo quando a quantidade de empréstimos ativos é exatamente igual ao limite permitido.

A especificação determina que a quantidade de empréstimos ativos deve ser estritamente inferior ao limite.

**Exemplo:**

- Tipo de usuário: ALUNO.
- Empréstimos ativos: 3.
- Multa pendente: 0.
- Possui atraso: false.
- Resultado esperado: false.
- Resultado obtido: true.

**Classificação:** operador relacional incorreto.

#### Defeito 09 — Multa superior ao limite não bloqueia empréstimo

**Trecho responsável:**

```java
(multaPendenteCentavos < TOLERANCIA_MULTA_CENTAVOS
    || !possuiAtraso)
```

**Causa identificada:**

A utilização do operador lógico `||` permite que apenas uma das condições seja verdadeira.

Consequentemente, um usuário com multa superior ao limite pode realizar um novo empréstimo quando não possui atrasos.

Além disso, a comparação utiliza o operador `<`, embora a especificação permita multas pendentes de até 1000 centavos, inclusive.

A utilização incorreta do operador lógico pode mascarar esse segundo problema de fronteira.

**Exemplo:**

- Multa pendente: 1001 centavos.
- Possui atraso: false.
- Resultado esperado: false.
- Resultado obtido: true.

**Classificação:** operador lógico incorreto e comparação relacional incompatível com a especificação.

#### Defeito 10 — Usuário com atraso pode realizar novo empréstimo

**Trecho responsável:**

```java
(multaPendenteCentavos < TOLERANCIA_MULTA_CENTAVOS
    || !possuiAtraso)
```

**Causa identificada:**

O mesmo operador lógico incorreto identificado no Defeito 09 permite que um usuário com empréstimos em atraso realize um novo empréstimo quando a multa pendente é inferior ao limite.

A especificação exige que todas as condições de autorização sejam satisfeitas simultaneamente.

**Exemplo:**

- Multa pendente: 0.
- Possui atraso: true.
- Resultado esperado: false.
- Resultado obtido: true.

**Classificação:** operador lógico incorreto.

**Relação com outros defeitos:** compartilha a causa lógica principal do Defeito 09.

#### Defeito 11 — Multa pendente negativa não gera exceção

**Trecho responsável:**

```java
if (emprestimosAtivos < 0) {
    throw new IllegalArgumentException("valores negativos");
}
```

**Causa identificada:**

A condição de validação verifica somente a quantidade de empréstimos ativos.

O parâmetro `multaPendenteCentavos` não é validado quanto à presença de valores negativos.

Consequentemente, o método pode aceitar uma multa pendente negativa sem lançar a exceção exigida.

**Classificação:** validação incompleta dos parâmetros de entrada.

### 6.7. Método podeRenovar

#### Defeito 12 — Professor pode renovar após atingir o limite

**Trecho responsável:**

```java
int maximo = (tipo == TipoUsuario.PROFESSOR) ? 4 : 2;
```

**Causa identificada:**

A expressão ternária estabelece quatro renovações como limite para professores.

Entretanto, a especificação determina um máximo de três renovações.

Como a condição de autorização verifica se `renovacoesFeitas` é inferior a `maximo`, um professor que já realizou três renovações ainda pode realizar uma quarta.

**Evidências complementares:**

- CB07: professor com quatro renovações, bloqueado corretamente.
- CB08: professor com cinco renovações, bloqueado corretamente.
- CB11: professor com três renovações e atraso, bloqueado corretamente.

O CB11 demonstra que, na implementação atual, a condição de atraso impede a autorização que seria indevidamente concedida pelo limite incorreto.

**Classificação:** valor incorreto em uma regra de negócio.

#### Defeito 13 — Visitantes conseguem renovar empréstimos

**Trecho responsável:**

```java
int maximo = (tipo == TipoUsuario.PROFESSOR) ? 4 : 2;
```

**Causa identificada:**

A expressão ternária diferencia professores dos demais tipos de usuários.

Consequentemente, alunos e visitantes recebem o mesmo limite de duas renovações.

A especificação determina que visitantes não podem realizar renovações.

**Evidências complementares:**

- CB09: visitante com duas renovações, bloqueado corretamente.
- CB12: visitante com uma renovação e reserva, bloqueado corretamente.
- CB13: visitante com uma renovação e atraso, bloqueado corretamente.

Os resultados aprovados demonstram situações em que outras condições da implementação impedem a renovação e mascaram o limite incorretamente atribuído aos visitantes.

**Classificação:** tratamento inadequado de categorias de usuários.

### 6.8. Método multaTotalCentavos

#### Defeito 14 — Multa total incorreta para um único empréstimo

**Trecho responsável:**

```java
for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++) {
    total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);
}
```

**Causa identificada:**

Os índices dos arrays em Java começam em zero.

Entretanto, a estrutura de repetição é inicializada com `i = 1`.

Quando o array possui apenas um elemento, a condição de repetição é falsa desde a primeira avaliação.

Consequentemente, nenhuma multa é calculada e o método retorna zero.

**Classificação:** erro de inicialização do índice da estrutura de repetição.

#### Defeito 15 — Soma incorreta das multas de vários empréstimos

**Trecho responsável:**

```java
for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++)
```

**Causa identificada:**

A inicialização incorreta do índice também compromete arrays com múltiplos elementos.

O primeiro empréstimo é ignorado durante a acumulação das multas.

Além disso, os defeitos existentes em `multaCentavos` podem alterar os valores individuais acumulados.

**Evidências complementares:**

| Teste | Vetor | Esperado | Obtido |
|---|---|---:|---:|
| CB14 | [5, 0] | 500 | 0 |
| CB15 | [0, 5] | 500 | 500 |

A comparação entre os testes demonstra que a posição do elemento influencia indevidamente o resultado.

Quando o primeiro elemento possui multa igual a zero, sua exclusão não modifica a soma, mascarando o defeito.

**Classificação:** erro de índice e possível propagação de defeitos.

**Relação com outros defeitos:** compartilha a causa principal do Defeito 14.

#### Defeito 16 — Cálculo incorreto de multas totais envolvendo professores

**Trecho responsável:**

```java
total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);
```

**Causa identificada:**

O cálculo da multa total depende dos valores retornados por `multaCentavos`.

Como esse método utiliza uma carência incorreta para professores, os valores acumulados também podem estar incorretos.

Dependendo da entrada, os defeitos de índice e de transição entre tarifas também podem influenciar o resultado.

**Evidência complementar:**

- Teste: CB21.
- Tipo de usuário: PROFESSOR.
- Vetor: [0, 3].
- Resultado esperado: 0 centavos.
- Resultado obtido: 100 centavos.

A escolha de zero na primeira posição neutraliza o erro de índice, permitindo isolar a propagação do defeito da carência.

**Classificação:** propagação de defeito de um método chamado.

**Relação com outros defeitos:** consequência do Defeito 05, podendo envolver outras falhas de cálculo.

#### Defeito 17 — Resultado incorreto quando a soma atinge ou ultrapassa o teto total

**Trecho responsável:**

```java
if (total > TETO_MULTA_TOTAL_CENTAVOS) {
    total = TETO_MULTA_CENTAVOS;
}
```

**Causa identificada:**

A condição verifica corretamente se o total ultrapassa 10000 centavos.

Entretanto, quando essa condição é verdadeira, o método atribui ao total a constante correspondente ao teto individual de 5000 centavos.

As constantes possuem valores diferentes:

```java
public static final int TETO_MULTA_CENTAVOS = 5000;
public static final int TETO_MULTA_TOTAL_CENTAVOS = 10000;
```

Durante a Fase 1, os resultados relacionados ao teto total também sofriam influência da exclusão do primeiro elemento do vetor e dos erros de cálculo das multas individuais.

Na Fase 2, foram elaborados casos específicos para neutralizar essas interferências.

**Evidências complementares:**

| Teste | Soma antes do teto | Esperado | Obtido |
|---|---:|---:|---:|
| CB16 | 9900 | 9900 | 9900 |
| CB17 | 10000 | 10000 | 10000 |
| CB18 | 10100 | 10000 | 5000 |

O CB18 confirma isoladamente a utilização da constante incorreta.

Nesse caso, o primeiro elemento do vetor é zero e nenhuma multa individual ultrapassa o teto de 5000 centavos.

**Classificação:** utilização de constante incorreta.

#### Defeito 18 — Elementos negativos não geram exceção

**Trechos responsáveis:**

```java
for (int i = 1; i < diasAtrasoPorEmprestimo.length; i++) {
    total += multaCentavos(tipo, diasAtrasoPorEmprestimo[i]);
}
```

**Causas identificadas:**

A aceitação de elementos negativos ocorre por dois mecanismos:

1. Quando o elemento negativo está na primeira posição, ele não é processado devido ao erro de inicialização do índice.
2. Quando o elemento negativo está em uma posição processada, ele é encaminhado para `multaCentavos`, que não realiza a validação exigida.

**Evidências complementares:**

| Teste | Vetor | Esperado | Obtido |
|---|---|---|---|
| CB19 | [-1, 0] | IllegalArgumentException | Nenhuma exceção |
| CB20 | [0, -1] | IllegalArgumentException | Nenhuma exceção |

Os testes permitem distinguir a exclusão indevida de um elemento da ausência de validação no método chamado.

**Classificação:** erro de índice e ausência de validação de entrada.

**Relação com outros defeitos:** relacionado aos Defeitos 07, 14 e 15.

### 6.9. Resumo das causas identificadas

| Defeito | Método | Causa principal |
|---|---|---|
| 01 | prazoDias | Retorno incorreto para visitantes |
| 02 | dataDevolucao | Verificação da data de retirada em vez da devolução |
| 03 | dataDevolucao | Propagação do Defeito 01 |
| 04 | multaCentavos | Limite incorreto da tarifa simples |
| 05 | multaCentavos | Carência de dois dias em vez de três |
| 06 | multaCentavos | Ausência de aplicação do teto individual |
| 07 | multaCentavos | Ausência de validação de dias negativos |
| 08 | podeEmprestar | Utilização de comparação inclusiva no limite de empréstimos |
| 09 | podeEmprestar | Operador lógico e comparação de multa incorretos |
| 10 | podeEmprestar | Operador lógico incorreto |
| 11 | podeEmprestar | Ausência de validação da multa pendente |
| 12 | podeRenovar | Limite incorreto para professores |
| 13 | podeRenovar | Visitantes tratados como alunos |
| 14 | multaTotalCentavos | Inicialização incorreta do índice |
| 15 | multaTotalCentavos | Exclusão do primeiro elemento e propagação de defeitos |
| 16 | multaTotalCentavos | Propagação do defeito da carência |
| 17 | multaTotalCentavos | Utilização da constante do teto individual |
| 18 | multaTotalCentavos | Exclusão de elementos e ausência de validação |

Os 18 registros representam grupos de manifestações de defeitos identificados durante a Fase 1.

Esses registros não correspondem necessariamente a 18 causas internas independentes, pois diferentes falhas podem possuir uma mesma origem ou resultar da combinação de múltiplos defeitos.

### 6.10. Relação entre os defeitos

O diagrama a seguir apresenta as principais relações de dependência e propagação identificadas durante a análise estrutural.

```mermaid
flowchart TD
    D01["Defeito 01: prazo incorreto"] --> D03["Defeito 03: devolução do visitante"]

    D04["Defeito 04: tarifa incorreta"] --> D15["Defeito 15: soma incorreta"]

    D05["Defeito 05: carência incorreta"] --> D16["Defeito 16: total de professores"]

    D06["Defeito 06: ausência do teto individual"] --> TOTAL["Multas individuais incorretas no total"]

    D07["Defeito 07: ausência de validação"] --> D18["Defeito 18: elementos negativos"]

    LOGICA["Operador lógico incorreto"] --> D09["Defeito 09: multa elevada"]
    LOGICA --> D10["Defeito 10: usuário em atraso"]

    INDICE["Índice inicial igual a 1"] --> D14["Defeito 14: empréstimo único"]
    INDICE --> D15
    INDICE --> D18
    INDICE --> TETO["Interferência nos testes do teto total"]

    CONSTANTE["Constante incorreta"] --> D17["Defeito 17: teto total"]
```

O diagrama evidencia que determinados defeitos não são independentes.

Uma implementação incorreta pode produzir falhas em diferentes métodos, especialmente quando existe dependência entre operações.

### 6.11. Contribuição dos testes de caixa-branca

A análise do código-fonte permitiu elaborar testes direcionados às causas internas dos defeitos.

Entre as principais contribuições dos testes complementares, destacam-se:

- CB01 e CB02: investigação da ausência de validação de entradas negativas em diferentes categorias de usuários.
- CB03 e CB04: isolamento do defeito da carência em diferentes faixas de cobrança.
- CB05: confirmação da ausência do teto individual para visitantes.
- CB07 a CB13: investigação das fronteiras implementadas e do mascaramento de defeitos de renovação.
- CB14 e CB15: isolamento do erro de inicialização do índice.
- CB16 a CB18: investigação das fronteiras do teto total.
- CB19 e CB20: distinção entre exclusão de elementos e ausência de validação.
- CB21 a CB23: confirmação da propagação de defeitos de `multaCentavos`.

Ao todo, foram adicionados 23 testes estruturais complementares.

Desses testes, 11 foram aprovados e 12 apresentaram falhas.

Os resultados aprovados contribuíram para a identificação de situações em que determinados defeitos são mascarados ou em que partes específicas da implementação apresentam comportamento correto.

Os resultados com falha forneceram evidências adicionais das divergências entre a implementação e a especificação.

### 6.12. Conclusão da análise das causas

A análise de caixa-branca permitiu relacionar as falhas observadas durante a Fase 1 às instruções responsáveis pelos comportamentos incorretos.

Foram identificados problemas relacionados a:

- Valores incorretos em regras de negócio.
- Operadores relacionais inadequados.
- Operadores lógicos incorretos.
- Utilização de variáveis e constantes inadequadas.
- Ausência de validação de parâmetros.
- Erros de inicialização de estruturas de repetição.
- Ausência de aplicação de limites monetários.
- Propagação de defeitos entre métodos.

A análise também demonstrou que diferentes falhas podem possuir uma mesma causa interna e que determinados defeitos podem ser mascarados dependendo das entradas utilizadas.

A cobertura estrutural de 100% obtida inicialmente não impediu a existência desses problemas.

Portanto, os testes de caixa-preta e caixa-branca são complementares: enquanto os primeiros identificam divergências entre o comportamento esperado e o observado, os segundos permitem investigar a estrutura interna e elaborar casos direcionados às causas das falhas.

O código-fonte de produção foi preservado integralmente, conforme as orientações da atividade.

### 6.13. Revisão e validação dos testes de dataDevolucao

#### 6.13.1. Objetivo

Durante a análise das causas dos defeitos, foram identificadas inconsistências nos casos de teste de `dataDevolucao` elaborados na Fase 1.

A revisão teve como objetivo garantir que os resultados esperados fossem definidos corretamente a partir da especificação, evitando atribuir à implementação falhas decorrentes de erros nos próprios testes.

#### 6.13.2. Inconsistências identificadas

| Teste original | Retirada | Data após 14 dias | Resultado esperado original | Problema |
|---|---|---|---|---|
| devolucaoNoSabadoDeveSerMantida | 30/10/2026 | 13/11/2026 | 13/11/2026 | A data calculada era sexta-feira |
| devolucaoNoDomingoDeveIrParaSegunda | 31/10/2026 | 14/11/2026 | 16/11/2026 | A data calculada era sábado e não deveria ser adiada |
| devolucaoNaSegundaDeveSerMantida | 01/11/2026 | 15/11/2026 | 16/11/2026 | A data calculada era domingo, não segunda-feira |

O segundo caso apresentava um resultado esperado incorreto, enquanto os demais não representavam adequadamente as situações descritas em seus nomes.

Consequentemente, a evidência original do Defeito 02 precisava ser revisada.

#### 6.13.3. Relação com a estrutura interna

A análise de caixa-branca demonstrou que a condição responsável pelo ajuste da data utiliza a variável `retirada` em vez da variável `devolucao`.

Para usuários do tipo ALUNO, o prazo de 14 dias corresponde exatamente a duas semanas. Dessa forma, a retirada e a devolução inicialmente calculada ocorrem no mesmo dia da semana.

Essa característica pode mascarar a utilização incorreta da variável.

Para usuários do tipo PROFESSOR, o prazo de 30 dias permite diferenciar os dias da semana da retirada e da devolução, tornando possível isolar o defeito.

#### 6.13.4. Casos revisados e complementares

| Teste | Tipo | Retirada | Esperado | Obtido | Resultado |
|---|---|---|---|---|---|
| devolucaoNoSabadoDeveSerMantida | ALUNO | 31/10/2026 | 14/11/2026 | 14/11/2026 | Aprovado |
| devolucaoNoDomingoDeveIrParaSegunda | PROFESSOR | 02/10/2026 | 02/11/2026 | 01/11/2026 | Falha |
| devolucaoNaSegundaDeveSerMantida | ALUNO | 09/11/2026 | 23/11/2026 | 23/11/2026 | Aprovado |
| retiradaNoDomingoComDevolucaoNaTercaDeveManterData | PROFESSOR | 01/11/2026 | 01/12/2026 | 02/12/2026 | Falha |

Os três primeiros casos substituíram os testes inconsistentes.

O quarto caso foi adicionado como teste complementar, direcionado à segunda manifestação do Defeito 02.

#### 6.13.5. Confirmação experimental do Defeito 02

As duas falhas observadas confirmam comportamentos distintos decorrentes da mesma causa interna.

**Manifestação 1 — Ausência de ajuste obrigatório**

- Retirada: sexta-feira, 02/10/2026.
- Prazo: 30 dias.
- Devolução inicialmente calculada: domingo, 01/11/2026.
- Resultado esperado: segunda-feira, 02/11/2026.
- Resultado obtido: domingo, 01/11/2026.

**Manifestação 2 — Ajuste indevido**

- Retirada: domingo, 01/11/2026.
- Prazo: 30 dias.
- Devolução inicialmente calculada: terça-feira, 01/12/2026.
- Resultado esperado: terça-feira, 01/12/2026.
- Resultado obtido: quarta-feira, 02/12/2026.

As duas manifestações foram confirmadas experimentalmente em 28/11/2026.

Não foi criado um novo registro de defeito, pois ambas decorrem da utilização incorreta da variável na mesma condição.

#### 6.13.6. Resultado da execução seletiva

| Indicador | Quantidade |
|---|---:|
| Testes executados | 9 |
| Aprovados | 6 |
| Falhas | 3 |
| Erros de execução | 0 |
| Ignorados | 0 |

As três falhas correspondem a duas manifestações do Defeito 02 e uma manifestação do Defeito 03.

#### 6.13.7. Resultado da suíte completa após a revisão

A suíte completa foi executada utilizando o comando `mvn clean test`.

| Classe | Testes executados | Aprovados | Falhas | Erros | Ignorados |
|---|---:|---:|---:|---:|---:|
| ExemploTest | 1 | 1 | 0 | 0 | 0 |
| RegrasBibliotecaTest | 106 | 64 | 42 | 0 | 0 |
| RegrasBibliotecaCaixaBrancaTest | 23 | 11 | 12 | 0 | 0 |
| **Total** | **130** | **76** | **54** | **0** | **0** |

O Maven concluiu a execução com `BUILD SUCCESS`, pois o projeto está configurado para não interromper a construção em decorrência de falhas nos testes.

#### 6.13.8. Comparação com os resultados anteriores

| Etapa | Testes executados | Aprovados | Falhas |
|---|---:|---:|---:|
| Suíte original da Fase 1 | 106 | 65 | 41 |
| Após testes complementares de multaCentavos | 112 | 66 | 46 |
| Após testes complementares de podeRenovar | 119 | 73 | 46 |
| Após testes complementares de multaTotalCentavos | 129 | 76 | 53 |
| Após revisão de dataDevolucao | 130 | 76 | 54 |

Ao longo da Fase 2, foram adicionados 23 testes na classe de caixa-branca e um teste complementar na classe original.

Também foram revisados três testes existentes, sem alterar a quantidade desses três casos.

O aumento na quantidade de falhas não representa uma regressão do código de produção, pois sua implementação permaneceu inalterada. Representa a ampliação da suíte e a identificação de comportamentos incorretos por meio de casos de teste mais direcionados.

#### 6.13.9. Conclusão da revisão

A revisão demonstrou que a qualidade dos casos de teste é tão importante quanto a cobertura estrutural.

Um teste pode executar determinada instrução ou ramificação e, ainda assim, não verificar corretamente o comportamento especificado.

A análise de caixa-branca permitiu identificar situações nas quais o defeito era mascarado, corrigir inconsistências nos resultados esperados e elaborar uma evidência complementar.

Os arquivos `PLANO-DE-TESTES.md` e `DEFEITOS.md` foram atualizados para refletir os casos revisados.

O histórico da Fase 1 foi preservado, e nenhuma alteração foi realizada no código-fonte de produção.

## 7. Comparação entre cobertura inicial e final

### 7.1. Objetivo da comparação

Esta seção apresenta a comparação entre os resultados obtidos inicialmente, utilizando a suíte de testes desenvolvida na Fase 1, e os resultados finais, após a análise estrutural, a implementação dos testes complementares de caixa-branca e a revisão dos casos de teste de `dataDevolucao`.

A comparação considera tanto as métricas de cobertura fornecidas pelo JaCoCo quanto a evolução da quantidade de testes e da capacidade de identificação e investigação de defeitos.

### 7.2. Execução final da suíte de testes

A execução final foi realizada em 28/11/2026, utilizando o seguinte comando:

```bash
mvn clean test
```

O comando `clean` remove os arquivos gerados anteriormente, permitindo que os relatórios sejam produzidos a partir de uma nova execução completa da suíte.

**Ambiente de execução:**

- Java: 17.0.21.1.
- Apache Maven: 3.10.2.
- JUnit Jupiter: 5.11.3.
- Maven Surefire: 3.5.2.
- JaCoCo: 0.8.12.

**Resultado obtido:**

```text
Tests run: 130, Failures: 54, Errors: 0, Skipped: 0

BUILD SUCCESS

Total time: 4.851 s
Finished at: 2026-11-28T19:40:54-03:00
```

A distribuição dos resultados por classe de teste foi a seguinte:

| Classe de teste | Executados | Aprovados | Falhas | Erros | Ignorados |
|---|---:|---:|---:|---:|---:|
| `ExemploTest` | 1 | 1 | 0 | 0 | 0 |
| `RegrasBibliotecaTest` | 106 | 64 | 42 | 0 | 0 |
| `RegrasBibliotecaCaixaBrancaTest` | 23 | 11 | 12 | 0 | 0 |
| **Total** | **130** | **76** | **54** | **0** | **0** |

O resultado `BUILD SUCCESS` não significa que todos os testes foram aprovados. O projeto utiliza a configuração `testFailureIgnore`, que permite a conclusão da execução do Maven mesmo quando existem falhas nos testes.

As falhas foram registradas pelo Maven Surefire e permanecem disponíveis nos relatórios individuais.

### 7.3. Cobertura final geral do projeto

O relatório geral foi gerado pelo JaCoCo e disponibilizado no seguinte caminho:

```text
target/site/jacoco/index.html
```

Os resultados finais foram:

| Métrica | Total | Cobertos | Não cobertos | Cobertura |
|---|---:|---:|---:|---:|
| Instruções | 204 | 204 | 0 | 100% |
| Ramificações | 40 | 40 | 0 | 100% |
| Linhas | 50 | 50 | 0 | 100% |
| Métodos | 10 | 10 | 0 | 100% |
| Classes | 2 | 2 | 0 | 100% |

A complexidade total registrada pelo JaCoCo foi de 31, com complexidade não coberta igual a zero.

**Evidência experimental:**

![Relatório final geral do JaCoCo](docs/evidencias/jacoco-final-geral.png)

### 7.4. Cobertura final da classe RegrasBiblioteca

O relatório individual da classe `RegrasBiblioteca` foi disponibilizado no seguinte caminho:

```text
target/site/jacoco/br.edu.biblioteca/RegrasBiblioteca.html
```

Os resultados finais foram:

| Métrica | Total | Cobertos | Não cobertos | Cobertura |
|---|---:|---:|---:|---:|
| Instruções | 183 | 183 | 0 | 100% |
| Ramificações | 40 | 40 | 0 | 100% |
| Linhas | 46 | 46 | 0 | 100% |
| Métodos | 9 | 9 | 0 | 100% |

A complexidade total da classe foi de 30, com complexidade não coberta igual a zero.

**Evidência experimental:**

![Relatório final da classe RegrasBiblioteca](docs/evidencias/jacoco-final-regras-biblioteca.png)

### 7.5. Cobertura individual dos métodos

A tabela a seguir apresenta os resultados finais de cobertura e complexidade de cada método da classe `RegrasBiblioteca`, conforme o relatório do JaCoCo.

| Método | Instruções | Ramificações | Complexidade | Complexidade não coberta | Linhas cobertas |
|---|---:|---:|---:|---:|---:|
| `prazoDias` | 100% | 100% | 3 | 0 | 5/5 |
| `dataDevolucao` | 100% | 100% | 3 | 0 | 6/6 |
| `limiteEmprestimos` | 100% | 100% | 3 | 0 | 5/5 |
| `multaCentavos` | 100% | 100% | 3 | 0 | 8/8 |
| `podeEmprestar` | 100% | 100% | 5 | 0 | 4/4 |
| `podeRenovar` | 100% | 100% | 6 | 0 | 5/5 |
| `multaTotalCentavos` | 100% | 100% | 4 | 0 | 9/9 |
| `exigirTipo` | 100% | 100% | 2 | 0 | 3/3 |
| `RegrasBiblioteca()` | 100% | N/A | 1 | 0 | 1/1 |
| **Total** | **100%** | **100%** | **30** | **0** | **46/46** |

A indicação N/A representa a ausência de ramificações no construtor, não caracterizando uma deficiência de cobertura.

### 7.6. Comparação entre cobertura inicial e final

#### 7.6.1. Cobertura geral do projeto

| Métrica | Inicial | Final | Variação |
|---|---:|---:|---:|
| Instruções cobertas | 204/204 | 204/204 | 0 |
| Ramificações cobertas | 40/40 | 40/40 | 0 |
| Linhas cobertas | 50/50 | 50/50 | 0 |
| Métodos cobertos | 10/10 | 10/10 | 0 |
| Classes cobertas | 2/2 | 2/2 | 0 |
| Cobertura de instruções | 100% | 100% | 0 p.p. |
| Cobertura de ramificações | 100% | 100% | 0 p.p. |
| Complexidade total | 31 | 31 | 0 |
| Complexidade não coberta | 0 | 0 | 0 |

#### 7.6.2. Cobertura da classe RegrasBiblioteca

| Métrica | Inicial | Final | Variação |
|---|---:|---:|---:|
| Instruções cobertas | 183/183 | 183/183 | 0 |
| Ramificações cobertas | 40/40 | 40/40 | 0 |
| Linhas cobertas | 46/46 | 46/46 | 0 |
| Métodos cobertos | 9/9 | 9/9 | 0 |
| Cobertura de instruções | 100% | 100% | 0 p.p. |
| Cobertura de ramificações | 100% | 100% | 0 p.p. |
| Complexidade total | 30 | 30 | 0 |
| Complexidade não coberta | 0 | 0 | 0 |

A cobertura inicial já atingia 100% das instruções e ramificações contabilizadas pelo JaCoCo.

Por esse motivo, não era possível aumentar esses percentuais com a inclusão de novos testes. Entretanto, a manutenção da cobertura máxima demonstra que a ampliação e a revisão da suíte não provocaram perda de cobertura estrutural.

### 7.7. Evolução da suíte de testes

Durante a Fase 2, a suíte foi ampliada progressivamente, conforme a análise estrutural dos métodos selecionados.

| Etapa | Testes executados | Aprovados | Falhas | Erros | Ignorados |
|---|---:|---:|---:|---:|---:|
| Suíte inicial da Fase 1 | 106 | 65 | 41 | 0 | 0 |
| Após testes de `multaCentavos` | 112 | 66 | 46 | 0 | 0 |
| Após testes de `podeRenovar` | 119 | 73 | 46 | 0 | 0 |
| Após testes de `multaTotalCentavos` | 129 | 76 | 53 | 0 | 0 |
| Após revisão de `dataDevolucao` | 130 | 76 | 54 | 0 | 0 |

A evolução pode ser resumida da seguinte maneira:

| Indicador | Inicial | Final | Diferença |
|---|---:|---:|---:|
| Testes executados | 106 | 130 | +24 |
| Testes aprovados | 65 | 76 | +11 |
| Falhas registradas | 41 | 54 | +13 |
| Erros de execução | 0 | 0 | 0 |
| Testes ignorados | 0 | 0 | 0 |
| Grupos de defeitos documentados | 18 | 18 | 0 |

O aumento percentual da quantidade de testes foi calculado por:

```text
Aumento percentual = ((130 - 106) / 106) × 100

Aumento percentual = 22,64%
```

Portanto, a suíte apresentou um crescimento de aproximadamente 22,64% em relação à quantidade inicial de testes.

O aumento de 24 testes corresponde a 23 testes estruturais complementares e um novo caso de teste associado à revisão de `dataDevolucao`.

### 7.8. Contribuição dos testes estruturais complementares

Os testes implementados especificamente para a análise de caixa-branca apresentaram os seguintes resultados:

| Método | Testes adicionais | Aprovados | Falhas |
|---|---:|---:|---:|
| `multaCentavos` | 6 | 1 | 5 |
| `podeRenovar` | 7 | 7 | 0 |
| `multaTotalCentavos` | 10 | 3 | 7 |
| **Total** | **23** | **11** | **12** |

Os testes complementares permitiram:

- Investigar valores-limite relacionados às multas e aos períodos de carência.
- Verificar o tratamento de entradas negativas para diferentes tipos de usuários.
- Explorar os limites de renovação implementados incorretamente.
- Investigar situações nas quais uma condição pode mascarar o efeito de outra.
- Confirmar que o primeiro elemento do vetor de atrasos é ignorado.
- Isolar o comportamento incorreto do teto da multa total.
- Verificar a propagação dos defeitos de `multaCentavos` para `multaTotalCentavos`.
- Confirmar comportamentos corretos em cenários complementares.

A revisão adicional de `dataDevolucao` também permitiu corrigir expectativas inconsistentes dos testes originais e confirmar experimentalmente as duas manifestações do Defeito 02.

### 7.9. Interpretação do aumento de falhas

A quantidade de falhas passou de 41 para 54 durante a Fase 2.

Esse aumento não representa uma deterioração do código-fonte de produção, uma vez que a implementação fornecida pelo professor foi preservada.

As 13 falhas adicionais correspondem à diferença líquida observada após a inclusão dos testes estruturais complementares e a revisão dos testes de devolução.

Também não representam necessariamente 13 novos defeitos independentes. Diferentes casos de teste podem revelar manifestações distintas de uma mesma causa interna.

Por esse motivo, foram mantidos os 18 grupos de defeitos documentados, complementando suas evidências e explicações por meio da análise estrutural.

### 7.10. Limitações das métricas de cobertura

A cobertura de instruções indica quais instruções do código foram executadas durante os testes.

A cobertura de ramificações indica quais alternativas das decisões contabilizadas pela ferramenta foram exercitadas.

Entretanto, atingir 100% nessas métricas não garante:

- Ausência de defeitos na implementação.
- Conformidade integral com a especificação.
- Cobertura de todos os caminhos possíveis.
- Cobertura de todas as combinações de entradas.
- Verificação de todos os valores-limite relevantes.
- Ausência de situações de mascaramento de defeitos.
- Correção dos resultados esperados definidos nos próprios testes.

Além disso, a execução de uma instrução não significa necessariamente que seu comportamento tenha sido verificado por uma asserção adequada.

A própria suíte desenvolvida demonstra essa limitação, pois apresenta 100% de cobertura estrutural segundo o JaCoCo e, simultaneamente, registra 54 falhas.

Assim, as métricas de cobertura devem ser utilizadas em conjunto com a análise da especificação, a qualidade dos casos de teste e a investigação das causas dos defeitos.

### 7.11. Considerações sobre a comparação

Embora os percentuais de cobertura tenham permanecido inalterados, a Fase 2 proporcionou uma ampliação qualitativa e quantitativa da suíte de testes.

O principal ganho não foi o aumento percentual da cobertura, mas o aprofundamento da análise dos comportamentos internos da implementação.

A utilização dos grafos de fluxo de controle, da complexidade ciclomática e dos caminhos independentes permitiu direcionar os testes para situações específicas, complementando as técnicas de caixa-preta empregadas anteriormente.

Os resultados demonstram que a cobertura estrutural é um indicador importante, mas não deve ser utilizada isoladamente como medida da qualidade de uma suíte de testes.

---

## 8. Conclusão

A Fase 2 teve como objetivo complementar os testes funcionais desenvolvidos na Fase 1 por meio da aplicação de técnicas de teste de caixa-branca.

Com a disponibilização do código-fonte da classe `RegrasBiblioteca`, tornou-se possível analisar diretamente a estrutura interna dos métodos, identificar decisões, condições, estruturas de repetição e dependências entre funcionalidades.

Foram realizadas análises estruturais detalhadas dos métodos `multaCentavos`, `podeRenovar` e `multaTotalCentavos`, incluindo:

- Construção dos grafos de fluxo de controle.
- Identificação dos nós e das arestas.
- Cálculo da complexidade ciclomática.
- Identificação de caminhos independentes.
- Associação dos caminhos aos casos de teste existentes.
- Elaboração de testes estruturais complementares.
- Investigação das causas internas dos defeitos.

A análise da complexidade ciclomática também permitiu compreender as diferenças entre uma representação simplificada do fluxo de controle e uma representação detalhada das condições compostas, especialmente no método `podeRenovar`.

A suíte inicial, composta por 106 testes, já apresentava 100% de cobertura de instruções e ramificações segundo o JaCoCo.

Após a implementação de 23 testes estruturais complementares e a inclusão de um novo teste durante a revisão de `dataDevolucao`, a suíte passou a conter 130 testes, representando um crescimento de aproximadamente 22,64%.

A execução final apresentou:

- 130 testes executados.
- 76 testes aprovados.
- 54 falhas registradas.
- Nenhum erro de execução.
- Nenhum teste ignorado.
- 100% de cobertura de instruções.
- 100% de cobertura de ramificações.
- 100% de cobertura de linhas.
- 100% de cobertura de métodos.

Os 18 grupos de defeitos documentados na Fase 1 foram analisados com base no código-fonte, permitindo identificar suas causas internas, relações de dependência e possíveis situações de mascaramento.

Também foi identificada e corrigida uma inconsistência nos casos de teste originais de `dataDevolucao`, demonstrando a importância da revisão dos próprios testes durante o processo de verificação e validação de software.

As falhas encontradas foram mantidas intencionalmente, pois o objetivo do trabalho consiste em identificar e documentar os comportamentos que não atendem à especificação, e não corrigir a implementação fornecida pelo professor.

Nenhuma alteração corretiva foi realizada no código-fonte de produção da classe `RegrasBiblioteca`.

Conclui-se que as técnicas de caixa-preta e caixa-branca são complementares. Enquanto os testes de caixa-preta permitem verificar o comportamento externo do sistema com base na especificação, os testes de caixa-branca possibilitam investigar sua estrutura interna, direcionar novos casos de teste e compreender as causas dos defeitos.

A manutenção de 100% de cobertura estrutural, mesmo diante das falhas identificadas, evidencia que a cobertura não deve ser interpretada como garantia de ausência de defeitos.

Dessa forma, a Fase 2 contribuiu para o aprimoramento da suíte de testes, da documentação técnica e da compreensão dos mecanismos internos responsáveis pelos comportamentos observados.