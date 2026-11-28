
package br.edu.biblioteca;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;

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

    // CB0 - Caminho C3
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
    
    // ========================================
    // FASE 2 - CAIXA-BRANCA
    // TESTES: podeRenovar
    // ========================================

    // CB07 - Caminho complementar a C4
    // Verifica a fronteira do limite implementado.

    @Test
    void cbRenovarProfessorComQuatroRenovacoesDeveBloquear() {
        assertFalse(regras.podeRenovar(
            TipoUsuario.PROFESSOR, 4, false, false
        ));
    }

    // CB08 - Caminho complementar a C4
    // Verifica uma quantidade acima do limite implementado.

    @Test
    void cbRenovarProfessorComCincoRenovacoesDeveBloquear() {
        assertFalse(regras.podeRenovar(
            TipoUsuario.PROFESSOR, 5, false, false
        ));
    }

    // CB09 - Caminho C4
    // Verifica o limite indevidamente atribuido ao visitante.

    @Test
    void cbRenovarVisitanteComDuasRenovacoesDeveBloquear() {
        assertFalse(regras.podeRenovar(
            TipoUsuario.VISITANTE, 2, false, false
        ));
    }

    // CB10 - Caminho C2
    // Verifica a validacao negativa para professores.

    @Test
    void cbRenovarProfessorComQuantidadeNegativaDeveLancarExcecao() {
        assertThrows(
            IllegalArgumentException.class,
            () -> regras.podeRenovar(
                TipoUsuario.PROFESSOR, -1, false, false
            )
        );
    }

    // CB11 - Caminho complementar a C6
    // Verifica o mascaramento do limite incorreto pelo atraso.

    @Test
    void cbRenovarProfessorNoLimiteEmAtrasoDeveBloquear() {
        assertFalse(regras.podeRenovar(
            TipoUsuario.PROFESSOR, 3, false, true
        ));
    }

    // CB12 - Caminho C5
    // Verifica o mascaramento da renovacao indevida pela reserva.

    @Test
    void cbRenovarVisitanteComUmaRenovacaoEReservaDeveBloquear() {
        assertFalse(regras.podeRenovar(
            TipoUsuario.VISITANTE, 1, true, false
        ));
    }

    // CB13 - Caminho C6
    // Verifica o mascaramento da renovacao indevida pelo atraso.

    @Test
    void cbRenovarVisitanteComUmaRenovacaoEAtrasoDeveBloquear() {
        assertFalse(regras.podeRenovar(
            TipoUsuario.VISITANTE, 1, false, true
        ));
    }
}