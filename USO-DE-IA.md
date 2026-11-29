# Registro de Uso de Inteligência Artificial

# Fase 1 — Testes de Caixa-preta

## 1. Ferramenta utilizada

- **Ferramenta:** ChatGPT (OpenAI)
- **Modelo:** GPT-6
- **Finalidade:** Apoio ao planejamento, elaboração, execução e documentação de testes de software.
- **Disciplina:** Engenharia de Software
- **Projeto:** Sistema de Biblioteca — Testes de Caixa-preta
- **Etapa:** Fase 1

## 2. Objetivo da utilização

A inteligência artificial foi utilizada como ferramenta de apoio durante a elaboração dos testes de caixa-preta para a biblioteca Java fornecida na atividade.

O objetivo foi auxiliar na interpretação das regras especificadas, identificação de classes de equivalência e valores-limite, construção de casos de teste com JUnit 5 e organização da documentação dos resultados.

A IA não foi utilizada para acessar, descompilar ou analisar o código interno do arquivo JAR fornecido.

## 3. Atividades realizadas com auxílio da IA

### 3.1. Interpretação da especificação

A IA auxiliou na compreensão dos requisitos funcionais dos sete métodos disponibilizados:

1. `prazoDias`
2. `dataDevolucao`
3. `limiteEmprestimos`
4. `multaCentavos`
5. `podeEmprestar`
6. `podeRenovar`
7. `multaTotalCentavos`

Foram discutidas as regras de prazo, limites de empréstimos, cálculo de multas, renovação e validação de entradas inválidas.

### 3.2. Planejamento dos testes

A IA auxiliou na identificação de:

- Classes de equivalência válidas e inválidas.
- Valores-limite e condições de fronteira.
- Casos de teste positivos e negativos.
- Cenários com valores nulos, negativos e combinações de condições.
- Resultados esperados conforme a especificação.

Os casos foram organizados no arquivo `PLANO-DE-TESTES.md`.

### 3.3. Implementação dos testes automatizados

A IA auxiliou na elaboração de métodos de teste utilizando Java e JUnit 5, incluindo as seguintes verificações:

- `assertEquals` para comparar valores esperados e obtidos.
- `assertTrue` e `assertFalse` para verificar condições booleanas.
- `assertThrows` para validar exceções previstas na especificação.

Os testes foram implementados no arquivo `src/test/java/br/edu/biblioteca/RegrasBibliotecaTest.java`.

Ao final, foram implementados 105 testes nessa classe, além do teste de exemplo já fornecido no projeto.

### 3.4. Execução e interpretação dos resultados

A execução foi realizada localmente, utilizando Maven e o comando:

`mvn test`

Os resultados apresentados pelo terminal foram compartilhados com a IA para auxiliar na identificação das divergências entre os valores esperados e os retornados pela biblioteca.

**Resultado consolidado:**

| Indicador | Quantidade |
|---|---:|
| Testes executados | 106 |
| Testes aprovados | 65 |
| Testes com falha | 41 |
| Erros de execução | 0 |
| Testes ignorados | 0 |

A IA auxiliou na interpretação dos relatórios do JUnit e na distinção entre falhas de comportamento e erros de execução.

Também foi esclarecido que a mensagem `BUILD SUCCESS` do Maven não significa necessariamente que todos os testes passaram, devido à configuração do projeto.

### 3.5. Documentação dos defeitos

A IA auxiliou na organização dos comportamentos incorretos identificados durante os testes, incluindo:

- Método testado.
- Entradas utilizadas.
- Resultado esperado.
- Resultado obtido.
- Técnica de teste aplicada.
- Descrição da divergência.

Os resultados foram organizados no arquivo `DEFEITOS.md`, com 18 registros de defeitos.

Falhas relacionadas foram agrupadas quando representavam um mesmo comportamento incorreto, evitando considerar automaticamente cada teste que falhou como um defeito independente.

## 4. Exemplos de solicitações feitas à IA

Durante a atividade, foram realizadas solicitações com objetivos semelhantes aos seguintes:

**Exemplo 1 — Planejamento:**

> Com base na especificação do método, identifique classes de equivalência e valores-limite e proponha casos de teste de caixa-preta.

**Exemplo 2 — Implementação:**

> Gere testes JUnit 5 para o método, utilizando os resultados esperados definidos pela especificação, sem consultar a implementação da biblioteca.

**Exemplo 3 — Análise de resultados:**

> Analise a saída do Maven, identifique quais testes falharam e compare os resultados esperados com os resultados obtidos.

**Exemplo 4 — Documentação:**

> Organize os defeitos encontrados com método, entrada, resultado esperado, resultado obtido e técnica de teste utilizada.

**Exemplo 5 — Revisão:**

> Verifique se os resultados dos testes e os registros de defeitos estão consistentes com as regras especificadas.

Esses exemplos representam os tipos de interação realizados durante o desenvolvimento, não necessariamente transcrições literais de todas as mensagens.

## 5. Verificação e correção das respostas da IA

As respostas da IA foram utilizadas como apoio e precisaram ser verificadas em relação à especificação e aos resultados reais dos testes.

Um exemplo ocorreu no teste `multaTotalAbaixoDoTeto`, com a entrada:

`ALUNO, [29, 29, 1]`

Inicialmente, a IA indicou incorretamente o valor esperado de 9800 centavos.

Após a revisão do cálculo, o resultado correto foi identificado:

- Primeiro empréstimo: 4800 centavos.
- Segundo empréstimo: 4800 centavos.
- Terceiro empréstimo: 100 centavos.
- Total: 9700 centavos.

O teste e a documentação foram corrigidos para utilizar 9700 centavos como resultado esperado.

Esse caso demonstra que as respostas da IA podem conter erros e não devem ser aceitas sem conferência.

## 6. Responsabilidade e limitações

A IA foi utilizada como ferramenta auxiliar, não como fonte de verdade para o comportamento esperado do sistema.

Os resultados esperados foram fundamentados nas regras da especificação, enquanto os resultados obtidos foram coletados por meio da execução real dos testes.

As falhas encontradas não foram consideradas evidência suficiente para determinar a causa interna dos problemas, pois a atividade utiliza a abordagem de caixa-preta.

Não foram realizadas alterações no arquivo JAR para corrigir os defeitos identificados.

## 7. Conclusão

O uso da inteligência artificial contribuiu para estruturar o planejamento dos testes, ampliar a cobertura de cenários, apoiar a implementação em JUnit 5 e organizar a documentação dos defeitos.

A execução final contemplou os sete métodos especificados, totalizando 106 testes, com 41 falhas observadas e 18 registros de defeitos.

A atividade demonstrou a importância de utilizar a IA de forma crítica, conferindo seus resultados e mantendo a especificação como referência para definir o comportamento correto do sistema.

---

# Fase 2 — Testes de Caixa-branca

## 1. Ferramenta utilizada

- **Ferramenta:** ChatGPT (OpenAI).
- **Modelo:** GPT-6.2.
- **Finalidade:** Apoio à análise estrutural, elaboração de testes complementares, investigação de defeitos e documentação técnica.
- **Disciplina:** Engenharia de Software.
- **Projeto:** Sistema de Biblioteca.
- **Etapa:** Fase 2 — Testes de Caixa-branca.

## 2. Objetivo da utilização

A inteligência artificial foi utilizada como ferramenta de apoio durante a análise estrutural do código-fonte da classe `RegrasBiblioteca`, disponibilizado pelo professor para a realização da Fase 2.

Diferentemente da Fase 1, na qual a implementação interna não poderia ser consultada, nesta etapa a análise do código-fonte passou a fazer parte da metodologia de teste.

O objetivo foi auxiliar na compreensão da estrutura interna dos métodos, elaboração dos grafos de fluxo de controle, cálculo da complexidade ciclomática, identificação de caminhos independentes e desenvolvimento de testes estruturais complementares.

A especificação permaneceu como referência para determinar os resultados esperados dos testes.

O código-fonte foi utilizado para direcionar os casos de teste e investigar as causas dos defeitos, não para substituir as regras estabelecidas na especificação.

## 3. Atividades realizadas com auxílio da IA

### 3.1. Preparação do ambiente

A IA auxiliou na integração dos arquivos disponibilizados pelo professor para a Fase 2, incluindo:

- Remoção da dependência do arquivo JAR utilizado na Fase 1.
- Substituição do arquivo `pom.xml`.
- Integração do código-fonte da biblioteca.
- Preservação dos testes existentes.
- Configuração do ambiente de execução.
- Utilização do Maven e do JaCoCo.

Durante a preparação, foi identificado um problema de compatibilidade entre a versão do Java utilizada inicialmente e a versão do JaCoCo disponibilizada no projeto.

A IA auxiliou na identificação do problema e na configuração do Java 17 para a execução dos testes e geração dos relatórios de cobertura.

### 3.2. Análise da cobertura inicial

A IA auxiliou na interpretação dos relatórios gerados pelo JaCoCo, considerando as seguintes métricas:

- Cobertura de instruções.
- Cobertura de ramificações.
- Cobertura de linhas.
- Cobertura de métodos.
- Cobertura de classes.
- Complexidade ciclomática.

A execução inicial da suíte desenvolvida na Fase 1 apresentou:

| Indicador | Resultado inicial |
|---|---:|
| Testes executados | 106 |
| Testes aprovados | 65 |
| Falhas | 41 |
| Erros de execução | 0 |
| Testes ignorados | 0 |
| Cobertura de instruções | 100% |
| Cobertura de ramificações | 100% |

Os resultados foram obtidos por meio da execução local dos testes e da análise dos relatórios efetivamente gerados pelo JaCoCo.

### 3.3. Construção dos grafos de fluxo de controle

A IA auxiliou na análise estrutural dos seguintes métodos:

1. `multaCentavos`
2. `podeRenovar`
3. `multaTotalCentavos`

Para cada método, foram analisados:

- Pontos de entrada e saída.
- Blocos de instruções.
- Estruturas condicionais.
- Estruturas de repetição.
- Nós e arestas do grafo.
- Possíveis caminhos de execução.

Os grafos foram representados utilizando a sintaxe Mermaid e documentados no arquivo `CAIXA-BRANCA.md`.

### 3.4. Cálculo da complexidade ciclomática

A IA auxiliou na aplicação das seguintes formas de cálculo da complexidade ciclomática:

- Quantidade de arestas menos a quantidade de nós, acrescida de dois.
- Quantidade de nós predicados acrescida de um.
- Contagem das regiões do grafo de fluxo de controle.

Também foram discutidas as diferenças entre uma representação simplificada do fluxo de controle e uma representação detalhada das condições compostas.

Essa distinção foi especialmente relevante para o método `podeRenovar`, cuja complexidade depende do nível de detalhamento utilizado para representar as condições booleanas e a avaliação de curto-circuito.

Os resultados foram comparados com as métricas fornecidas pelo JaCoCo.

### 3.5. Identificação de caminhos independentes

A IA auxiliou na identificação dos caminhos independentes dos métodos analisados e na associação desses caminhos aos casos de teste existentes.

Essa atividade permitiu avaliar quais comportamentos já eram exercitados pela suíte da Fase 1 e identificar oportunidades para a elaboração de testes complementares.

Também foi discutida a diferença entre cobertura de ramificações e cobertura de caminhos, uma vez que atingir 100% de cobertura de ramificações não garante a execução de todas as combinações possíveis de caminhos.

### 3.6. Elaboração de testes estruturais complementares

A IA auxiliou diretamente na elaboração do código dos testes complementares utilizando Java e JUnit 5.

Os testes foram organizados no arquivo:

`src/test/java/br/edu/biblioteca/RegrasBibliotecaCaixaBrancaTest.java`

Foram elaborados 23 testes complementares, distribuídos da seguinte maneira:

| Método | Testes adicionais | Aprovados | Falhas |
|---|---:|---:|---:|
| `multaCentavos` | 6 | 1 | 5 |
| `podeRenovar` | 7 | 7 | 0 |
| `multaTotalCentavos` | 10 | 3 | 7 |
| **Total** | **23** | **11** | **12** |

Os casos foram direcionados para situações como:

- Valores-limite.
- Entradas negativas.
- Períodos de carência.
- Limites de renovação.
- Condições compostas.
- Mascaramento de defeitos.
- Índices de vetores.
- Limites individuais e acumulados de multas.
- Propagação de defeitos entre métodos.

Os resultados esperados foram definidos com base na especificação, enquanto os resultados obtidos foram coletados por meio da execução real dos testes.

### 3.7. Investigação das causas dos defeitos

A IA auxiliou na análise das causas internas dos 18 grupos de defeitos documentados na Fase 1.

Com acesso ao código-fonte, foi possível relacionar os comportamentos incorretos a problemas como:

- Retorno de valores incorretos.
- Utilização de variáveis inadequadas em condições.
- Operadores relacionais incorretos.
- Operadores lógicos inadequados.
- Ausência de validações.
- Ausência de limites previstos na especificação.
- Inicialização incorreta de índices.
- Utilização de constantes inadequadas.
- Propagação de defeitos entre métodos.

A análise também permitiu identificar situações nas quais diferentes falhas possuíam uma mesma causa interna.

Os resultados foram documentados no arquivo `CAIXA-BRANCA.md`, preservando os registros de defeitos existentes.

### 3.8. Revisão dos testes de dataDevolucao

Durante a análise estrutural, foram identificadas inconsistências em três casos de teste elaborados na Fase 1.

A IA auxiliou na revisão das datas utilizadas, na verificação dos dias da semana e na elaboração de novos cenários capazes de diferenciar o dia da retirada do dia da devolução.

Foram revisados três testes existentes e adicionado um teste complementar.

A revisão confirmou experimentalmente duas manifestações do Defeito 02:

- Ausência de ajuste quando a devolução calculada ocorre em domingo.
- Ajuste indevido quando a retirada ocorre em domingo, mas a devolução não.

Os seguintes arquivos foram atualizados:

- `RegrasBibliotecaTest.java`
- `PLANO-DE-TESTES.md`
- `DEFEITOS.md`
- `CAIXA-BRANCA.md`

O histórico original da Fase 1 foi preservado no Git.

### 3.9. Execução e interpretação dos resultados finais

A execução dos testes foi realizada localmente utilizando Maven.

A IA auxiliou na elaboração dos comandos de execução seletiva e completa, bem como na interpretação das falhas apresentadas pelo JUnit e pelo Maven Surefire.

O comando utilizado para a execução completa e geração dos relatórios finais foi:

`mvn clean test`

Os resultados finais foram:

| Indicador | Resultado |
|---|---:|
| Testes executados | 130 |
| Testes aprovados | 76 |
| Falhas | 54 |
| Erros de execução | 0 |
| Testes ignorados | 0 |
| Cobertura de instruções | 100% |
| Cobertura de ramificações | 100% |
| Cobertura de linhas | 100% |
| Cobertura de métodos | 100% |

As evidências foram coletadas a partir dos relatórios reais gerados pelo JaCoCo e armazenadas na pasta `docs/evidencias/`.

A IA também auxiliou na comparação entre os resultados iniciais e finais, esclarecendo que a manutenção de 100% de cobertura não elimina a necessidade de novos casos de teste.

### 3.10. Documentação e controle de versão

A IA auxiliou na elaboração e organização do documento `CAIXA-BRANCA.md`, incluindo:

- Descrição do ambiente de execução.
- Registro da cobertura inicial.
- Grafos de fluxo de controle.
- Cálculos de complexidade ciclomática.
- Identificação de caminhos independentes.
- Associação entre caminhos e casos de teste.
- Documentação dos testes complementares.
- Análise das causas dos defeitos.
- Comparação entre cobertura inicial e final.
- Conclusão da Fase 2.

Também foram sugeridos comandos Git, mensagens de commit e uma sequência incremental de desenvolvimento.

As alterações nos arquivos, execuções dos testes, commits e envios ao GitHub foram realizados localmente pelo responsável pelo projeto.

## 4. Exemplos de solicitações feitas à IA

Durante a Fase 2, foram realizadas solicitações com objetivos semelhantes aos seguintes:

**Exemplo 1 — Análise estrutural:**

> Analise o código-fonte do método e identifique seus blocos de instruções, decisões e possíveis caminhos de execução.

**Exemplo 2 — Grafo de fluxo de controle:**

> Elabore um grafo de fluxo de controle utilizando Mermaid, identificando os nós, as arestas e as condições de decisão.

**Exemplo 3 — Complexidade ciclomática:**

> Calcule a complexidade ciclomática do método utilizando a quantidade de nós, arestas, predicados e regiões do grafo.

**Exemplo 4 — Caminhos independentes:**

> Identifique os caminhos independentes do método e associe cada caminho aos testes já implementados na Fase 1.

**Exemplo 5 — Testes complementares:**

> Proponha testes de caixa-branca que explorem situações ainda não verificadas, evitando repetir os casos de teste existentes e utilizando a especificação para definir os resultados esperados.

**Exemplo 6 — Investigação de defeitos:**

> Relacione os defeitos identificados na Fase 1 aos respectivos trechos do código-fonte, explicando suas causas e consequências.

**Exemplo 7 — Revisão dos testes:**

> Verifique se as datas utilizadas nos testes de dataDevolucao correspondem aos dias da semana indicados e se os resultados esperados estão de acordo com a especificação.

**Exemplo 8 — Cobertura estrutural:**

> Analise os relatórios do JaCoCo e explique como uma suíte pode apresentar 100% de cobertura de instruções e ramificações mesmo contendo testes com falhas.

**Exemplo 9 — Documentação:**

> Organize os resultados da análise estrutural, os casos de teste complementares e as evidências experimentais no documento da Fase 2.

Esses exemplos representam os tipos de interação realizados durante o desenvolvimento, não necessariamente transcrições literais de todas as mensagens.

## 5. Verificação e correção das respostas da IA

As respostas da IA foram utilizadas como apoio e verificadas em relação à especificação, ao código-fonte e aos resultados experimentais.

Durante o desenvolvimento, foram identificadas situações que demonstraram a necessidade dessa verificação.

### 5.1. Inconsistências nos testes de dataDevolucao

A revisão estrutural revelou que alguns casos de teste elaborados com auxílio da IA na Fase 1 utilizavam datas que não correspondiam aos dias da semana indicados em seus nomes.

Um dos testes utilizava a seguinte entrada:

- Tipo de usuário: ALUNO.
- Retirada: 31/10/2026.
- Prazo: 14 dias.
- Resultado esperado original: 16/11/2026.

Entretanto, a soma de 14 dias à data de retirada resulta em 14/11/2026, um sábado.

Como a especificação determina o adiamento somente para devoluções previstas em domingo, o resultado esperado original estava incorreto.

A inconsistência foi corrigida durante a Fase 2.

Também foram elaborados casos utilizando o tipo PROFESSOR, cujo prazo de 30 dias permitiu diferenciar o dia da semana da retirada do dia da devolução.

Esses casos foram executados e confirmaram experimentalmente o defeito identificado na análise do código-fonte.

### 5.2. Filtro de execução seletiva do Maven

Durante a revisão dos testes de `dataDevolucao`, a IA sugeriu inicialmente um filtro de execução baseado em padrões presentes nos nomes dos métodos.

O filtro selecionou apenas cinco dos nove testes relacionados à funcionalidade.

Após a análise do resultado, o comando foi revisado para selecionar explicitamente os nove métodos de teste.

A nova execução apresentou nove testes executados, seis aprovados e três falhas, conforme os resultados previstos.

Esse caso demonstrou a importância de verificar não apenas o resultado dos testes, mas também se todos os casos pretendidos foram efetivamente executados.

### 5.3. Validação das métricas de cobertura

Os valores de cobertura previstos pela IA não foram considerados suficientes como evidência experimental.

A confirmação da cobertura inicial e final foi realizada mediante a execução local dos testes e a inspeção dos relatórios efetivamente produzidos pelo JaCoCo.

As capturas de tela foram preservadas como evidências dos resultados obtidos.

### 5.4. Interpretação da complexidade ciclomática

Durante a análise do método `podeRenovar`, foram consideradas diferentes formas de representar as condições compostas no grafo de fluxo de controle.

A representação simplificada e a representação detalhada produzem valores diferentes de complexidade ciclomática.

Essa diferença foi explicitada na documentação, evitando apresentar os resultados como equivalentes sem considerar os respectivos critérios de contagem.

## 6. Responsabilidade e limitações

A inteligência artificial foi utilizada como ferramenta auxiliar durante o desenvolvimento da atividade, incluindo a geração de sugestões de código de teste e de documentação técnica.

As respostas fornecidas pela IA não foram consideradas automaticamente corretas.

Os resultados esperados foram fundamentados na especificação, enquanto os resultados obtidos foram coletados por meio da execução real dos testes.

O acesso ao código-fonte ocorreu somente após sua disponibilização pelo professor para a Fase 2.

A implementação original da classe `RegrasBiblioteca` foi preservada, conforme as orientações da atividade.

Não foram realizadas alterações corretivas no código-fonte de produção para eliminar as falhas identificadas.

As decisões sobre a aplicação das sugestões, a execução dos testes e o versionamento dos arquivos permaneceram sob responsabilidade do responsável pelo projeto.

## 7. Conclusão

O uso da inteligência artificial contribuiu para a análise estrutural do código-fonte, elaboração dos grafos de fluxo de controle, cálculo da complexidade ciclomática, identificação de caminhos independentes, desenvolvimento de testes complementares e investigação das causas dos defeitos.

A suíte inicial, composta por 106 testes, foi ampliada para 130 testes, incluindo 23 testes estruturais complementares e um novo caso relacionado à revisão de `dataDevolucao`.

A execução final registrou 76 testes aprovados, 54 falhas, nenhum erro de execução e nenhum teste ignorado.

A cobertura de instruções e ramificações permaneceu em 100%, demonstrando que o principal ganho da Fase 2 esteve na qualidade dos casos de teste e no aprofundamento da investigação dos defeitos.

A revisão das inconsistências identificadas nos testes originais também demonstrou que as respostas produzidas pela inteligência artificial precisam ser avaliadas criticamente.

Conclui-se que a IA pode contribuir para o desenvolvimento e a documentação de atividades de teste de software, desde que suas sugestões sejam verificadas e utilizadas em conjunto com a especificação, a análise técnica e as evidências experimentais.

---

# Uso de inteligência artificial — Fase 3 (TDD)

## Ferramenta utilizada

ChatGPT, da OpenAI.

## Finalidades de utilização

A inteligência artificial foi utilizada como ferramenta de apoio durante o desenvolvimento da classe `FilaReservas`, auxiliando nas seguintes atividades:

- Interpretação das regras de negócio.
- Planejamento dos 34 casos de teste.
- Geração de sugestões de código Java e testes JUnit.
- Organização dos ciclos Red-Green-Refactor.
- Sugestão de comandos Maven e Git.
- Interpretação dos resultados de compilação e execução dos testes.
- Refatoração dos métodos de validação e busca.
- Elaboração da documentação da fase 3.

## Processo de desenvolvimento

Inicialmente, os ciclos TDD foram realizados individualmente, com a criação dos testes antes das respectivas implementações.

Posteriormente, por decisão do integrante responsável pelo desenvolvimento, os ciclos passaram a agrupar regras relacionadas, reduzindo a quantidade de commits e execuções necessárias.

Essa abordagem é menos granular que a realização de um ciclo individual para cada teste, mas preservou a criação dos testes antes das implementações correspondentes.

A inteligência artificial também orientou a inclusão de testes complementares que já eram aprovados pelo código existente, sem introduzir falhas artificiais.

## Verificação das sugestões

Os códigos sugeridos foram inseridos no projeto pelo integrante responsável, que realizou as execuções locais do Maven e os commits no Git.

Os resultados foram compartilhados com a ferramenta para análise e orientação das etapas seguintes.

As sugestões de implementação e refatoração foram verificadas por meio dos testes automatizados.

## Resultado final

Após a refatoração, foram executados os testes das três fases do projeto.

Dos 164 testes executados, 110 foram aprovados e 54 apresentaram falhas relacionadas às fases anteriores.

Todos os 34 testes da classe `FilaReservasTest` foram aprovados.

A inteligência artificial atuou como ferramenta de apoio à elaboração do código, dos testes e da documentação, enquanto a execução local, o versionamento e a verificação dos resultados foram realizados pelo integrante responsável.

Os resultados locais não substituem os testes de aceitação do professor.