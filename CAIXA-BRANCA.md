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

Análise pendente.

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