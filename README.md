# Kit da fase 1 (caixa-preta)

- `lib/biblioteca-1.0.jar`: o sistema da biblioteca, compilado. Ele contém defeitos.
- `src/test/java`: escrevam aqui os testes (JUnit 5). Há um exemplo em `ExemploTest.java`.
- A especificação do sistema está no Anexo A do enunciado.

Para rodar: abram a pasta como projeto Maven (IntelliJ, VS Code ou Eclipse) ou usem `mvn test`.
Requer JDK 17 ou superior.

Testes que falham são esperados: o resultado esperado vem da especificação, então uma falha
indica um possível defeito. Nunca ajustem o valor esperado para o que o sistema devolve.

Façam um repositório git desta pasta desde já: o histórico será usado na fase 3.

## Testes de caixa-preta — Fase 1

Este repositório contém os testes de caixa-preta desenvolvidos para o sistema de biblioteca, utilizando Java, JUnit 5 e Maven.

Os testes foram elaborados com base na especificação funcional do sistema, utilizando técnicas de partição de equivalência e análise de valores-limite.

### Resultados

- **106 testes executados**, incluindo o teste de exemplo.
- **65 testes aprovados.**
- **41 testes com falha.**
- **0 erros de execução.**
- **18 registros de defeitos documentados.**

As falhas são esperadas nesta etapa, pois a biblioteca fornecida contém defeitos intencionais.

### Documentação

- `PLANO-DE-TESTES.md`: planejamento, técnicas utilizadas e resultados dos testes.
- `DEFEITOS.md`: registro das divergências identificadas.
- `USO-DE-IA.md`: documentação da utilização de inteligência artificial durante a atividade.

### Execução

Para executar todos os testes:

```bash
mvn test
```

**Requisito:** JDK 17 ou superior.

## Fase 2 — Caixa-branca

Análise estrutural do código-fonte da classe `RegrasBiblioteca`, utilizando técnicas de testes caixa-branca e a ferramenta JaCoCo.

### Atividades realizadas

- Análise do código-fonte fornecido pelo professor.
- Elaboração dos grafos de fluxo de controle.
- Cálculo da complexidade ciclomática.
- Identificação de caminhos independentes.
- Implementação de 23 testes adicionais de caixa-branca.
- Identificação das causas dos defeitos encontrados.
- Análise da cobertura inicial e final com JaCoCo.
- Revisão dos testes da fase 1.

### Métodos analisados

- `multaCentavos`
- `podeRenovar`
- `multaTotalCentavos`

### Documentação

- [Documentação de caixa-branca](CAIXA-BRANCA.md)
- [Plano de testes](PLANO-DE-TESTES.md)
- [Registro de defeitos](DEFEITOS.md)
- [Testes de caixa-branca](src/test/java/br/edu/biblioteca/RegrasBibliotecaCaixaBrancaTest.java)
- [Registro de uso de inteligência artificial](USO-DE-IA.md)

### Resultados ao final da fase 2

| Indicador | Resultado |
|---|---:|
| Total de testes executados | 130 |
| Testes aprovados | 76 |
| Falhas esperadas | 54 |
| Erros de execução | 0 |
| Testes adicionais de caixa-branca | 23 |
| Cobertura de instruções de RegrasBiblioteca | 100% |
| Cobertura de branches de RegrasBiblioteca | 100% |

As falhas identificadas correspondem aos defeitos presentes na implementação fornecida pelo professor, cujo código-fonte foi preservado.

### Executar somente os testes de caixa-branca

```bash
mvn clean "-Dtest=RegrasBibliotecaCaixaBrancaTest" test
```

### Gerar o relatório de cobertura

```bash
mvn clean test
```

O relatório do JaCoCo é gerado em `target/site/jacoco/index.html`.

### Evidências de cobertura

- [Cobertura inicial — Geral](docs/evidencias/jacoco-inicial-geral.png)
- [Cobertura inicial — RegrasBiblioteca](docs/evidencias/jacoco-inicial-regras-biblioteca.png)
- [Cobertura final — Geral](docs/evidencias/jacoco-final-geral.png)
- [Cobertura final — RegrasBiblioteca](docs/evidencias/jacoco-final-regras-biblioteca.png)

## Fase 3 — TDD

Implementação da classe `FilaReservas` utilizando desenvolvimento orientado a testes.

### Documentação

- [Documentação TDD](TDD.md)
- [Registro de uso de inteligência artificial](USO-DE-IA.md)
- [Implementação da fila de reservas](src/main/java/br/edu/biblioteca/FilaReservas.java)
- [Testes da fila de reservas](src/test/java/br/edu/biblioteca/FilaReservasTest.java)

### Executar somente os testes da fase 3

```bash
mvn clean "-Dtest=FilaReservasTest" test
```

Resultado final: 34 testes executados, 34 aprovados, nenhuma falha.

### Executar todos os testes

```bash
mvn clean test
```

Resultado final: 164 testes executados, 110 aprovados e 54 falhas esperadas referentes aos defeitos identificados nas fases anteriores.