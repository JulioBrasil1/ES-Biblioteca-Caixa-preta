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

Análise pendente.

### 4.3. multaTotalCentavos

Análise pendente.

## 5. Testes estruturais complementares

Seção a ser preenchida após a análise dos grafos de fluxo de controle e dos caminhos independentes.

## 6. Análise das causas dos defeitos

Seção a ser preenchida após a análise estrutural do código-fonte.

## 7. Comparação entre cobertura inicial e final

| Métrica da classe RegrasBiblioteca | Inicial | Final |
|---|---:|---:|
| Cobertura de instruções | 100% | A medir |
| Cobertura de ramificações | 100% | A medir |
| Cobertura de linhas | 100% | A medir |
| Cobertura de métodos | 100% | A medir |

## 8. Conclusão

Seção a ser preenchida após a conclusão dos testes de caixa-branca.