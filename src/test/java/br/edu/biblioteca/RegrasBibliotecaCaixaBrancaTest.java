
package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class RegrasBibliotecaCaixaBrancaTest {

    private final RegrasBiblioteca regras = new RegrasBiblioteca();

    // ========================================
    // FASE 2 - CAIXA-BRANCA
    // TESTES: multaCentavos
    // ========================================

    // CB01 - Caminho C2
    // Verifica se Math.max mascara uma entrada negativa.

    @Test
    void cbMultaProfessorComAtrasoNegativoDeveLancarExcecao() {
        assertThrows(
            IllegalArgumentException.class,
            () -> regras.multaCentavos(TipoUsuario.PROFESSOR, -1)
        );
    }

    // CB02 - Caminho C1
    // Verifica a ausencia de validacao para visitantes.

    @Test
    void cbMultaVisitanteComAtrasoNegativoDeveLancarExcecao() {
        assertThrows(
            IllegalArgumentException.class,
            () -> regras.multaCentavos(TipoUsuario.VISITANTE, -1)
        );
    }

    // CB03 - Caminho C2
    // Isola o defeito da carencia na tarifa simples.

    @Test
    void cbMultaProfessorComDozeDiasDeveRespeitarCarencia() {
        assertEquals(
            900,
            regras.multaCentavos(TipoUsuario.PROFESSOR, 12)
        );
    }

    // CB04 - Caminho C4
    // Verifica o efeito da carencia proximo ao teto.

    @Test
    void cbMultaProfessorComTrintaEDoisDiasDeveSer4800() {
        assertEquals(
            4800,
            regras.multaCentavos(TipoUsuario.PROFESSOR, 32)
        );
    }

    // CB05 - Caminho C3
    // Verifica a ausencia do teto individual para visitantes.

    @Test
    void cbMultaVisitanteComTrintaEUmDiasDeveRespeitarTeto() {
        assertEquals(
            5000,
            regras.multaCentavos(TipoUsuario.VISITANTE, 31)
        );
    }

    // CB06 - Caminho C3
    // Verifica a tarifa progressiva apos o limite defeituoso.

    @Test
    void cbMultaVisitanteComDozeDiasDeveAplicarTarifaProgressiva() {
        assertEquals(
            1400,
            regras.multaCentavos(TipoUsuario.VISITANTE, 12)
        );
    }
}
