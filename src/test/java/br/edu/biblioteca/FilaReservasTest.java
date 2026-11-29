
package br.edu.biblioteca;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class FilaReservasTest {

    // TDD01 - R1: uma fila nova possui tamanho zero.
    @Test
    void filaNovaDeveTerTamanhoZero() {
        FilaReservas fila = new FilaReservas();

        assertEquals(0, fila.tamanho());
    }

    // TDD02 - R1: uma fila vazia nao possui proximo usuario.
    @Test
    void filaVaziaDeveRetornarOptionalVazio() {
        FilaReservas fila = new FilaReservas();

        assertEquals(Optional.empty(), fila.proximo());
    }

    // TDD03 - R2: reservar um aluno aumenta o tamanho da fila.
    @Test
    void reservarAlunoDeveAumentarTamanho() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertEquals(1, fila.tamanho());
    }

    // TDD04 - R2: proximo retorna o aluno reservado.
    @Test
    void proximoDeveRetornarAlunoReservado() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertEquals(Optional.of("Ana"), fila.proximo());
    }

    // TDD05 - R2: proximo remove o usuario retornado.
    @Test
    void proximoDeveRemoverUsuarioRetornado() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        fila.proximo();

        assertEquals(0, fila.tamanho());
    }

    // TDD06 - R2: alunos sao atendidos na ordem de chegada.
    @Test
    void alunosDevemSerAtendidosNaOrdemDeChegada() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.ALUNO);

        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Bruno"), fila.proximo());
        assertEquals(Optional.of("Carlos"), fila.proximo());

        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }

    // TDD07 - R3: professores possuem prioridade sobre alunos.
    @Test
    void professorDeveTerPrioridadeSobreAlunos() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);

        assertEquals(Optional.of("Carlos"), fila.proximo());
    }

    // TDD08 - R3: professores sao atendidos na ordem de chegada.
    @Test
    void professoresDevemSerAtendidosNaOrdemDeChegada() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Daniel", TipoUsuario.PROFESSOR);
        fila.reservar("Eduardo", TipoUsuario.PROFESSOR);

        assertEquals(Optional.of("Carlos"), fila.proximo());
        assertEquals(Optional.of("Daniel"), fila.proximo());
        assertEquals(Optional.of("Eduardo"), fila.proximo());

        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }

    // TDD09 - R3: prioridade preserva a ordem de cada categoria.
    @Test
    void prioridadeDevePreservarOrdemDeChegadaDasCategorias() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Daniel", TipoUsuario.PROFESSOR);
        fila.reservar("Eva", TipoUsuario.ALUNO);

        assertEquals(5, fila.tamanho());

        assertEquals(Optional.of("Carlos"), fila.proximo());
        assertEquals(Optional.of("Daniel"), fila.proximo());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Bruno"), fila.proximo());
        assertEquals(Optional.of("Eva"), fila.proximo());

        assertEquals(0, fila.tamanho());
        assertEquals(Optional.empty(), fila.proximo());
    }

    // TDD10 - R4: visitantes nao podem reservar.
    @Test
    void visitanteNaoDeveReservar() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Ana", TipoUsuario.VISITANTE));

        assertEquals(0, fila.tamanho());
    }

    // TDD11 - R5: usuario duplicado deve ser rejeitado.
    @Test
    void usuarioDuplicadoDeveSerRejeitado() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Ana", TipoUsuario.ALUNO));

        assertEquals(1, fila.tamanho());
    }

    // TDD12 - R5: mudar o tipo nao permite duplicidade.
    @Test
    void usuarioDuplicadoComTipoDiferenteDeveSerRejeitado() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Ana", TipoUsuario.PROFESSOR));

        assertEquals(1, fila.tamanho());
    }

    // TDD13 - R6: cinco reservas sao permitidas.
    @Test
    void filaDeveAceitarCincoReservas() {
        FilaReservas fila = new FilaReservas();

        for (int i = 1; i <= 5; i++) {
            fila.reservar("Aluno" + i, TipoUsuario.ALUNO);
        }

        assertEquals(5, fila.tamanho());
    }

    // TDD14 - R6: sexta reserva de aluno deve ser rejeitada.
    @Test
    void sextaReservaDeAlunoDeveSerRejeitada() {
        FilaReservas fila = new FilaReservas();

        for (int i = 1; i <= 5; i++) {
            fila.reservar("Aluno" + i, TipoUsuario.ALUNO);
        }

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Aluno6", TipoUsuario.ALUNO));

        assertEquals(5, fila.tamanho());
    }

    // TDD15 - R6: prioridade nao permite exceder a capacidade.
    @Test
    void sextaReservaDeProfessorDeveSerRejeitada() {
        FilaReservas fila = new FilaReservas();

        for (int i = 1; i <= 5; i++) {
            fila.reservar("Aluno" + i, TipoUsuario.ALUNO);
        }

        assertThrows(IllegalStateException.class,
                () -> fila.reservar("Professor1", TipoUsuario.PROFESSOR));

        assertEquals(5, fila.tamanho());
    }

    // TDD16 - R6: remover uma reserva libera espaco.
    @Test
    void removerReservaDeveLiberarEspaco() {
        FilaReservas fila = new FilaReservas();

        for (int i = 1; i <= 5; i++) {
            fila.reservar("Aluno" + i, TipoUsuario.ALUNO);
        }

        assertEquals(Optional.of("Aluno1"), fila.proximo());

        fila.reservar("Aluno6", TipoUsuario.ALUNO);

        assertEquals(5, fila.tamanho());
    }

    // TDD17 - R7: cancelar usuario existente retorna true.
    @Test
    void cancelarUsuarioExistenteDeveRetornarTrue() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertTrue(fila.cancelar("Ana"));
    }

    // TDD18 - R7: cancelar reduz o tamanho da fila.
    @Test
    void cancelarDeveReduzirTamanho() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);

        fila.cancelar("Ana");

        assertEquals(1, fila.tamanho());
    }

    // TDD19 - R7: cancelar usuario inexistente retorna false.
    @Test
    void cancelarUsuarioInexistenteDeveRetornarFalse() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertFalse(fila.cancelar("Bruno"));
        assertEquals(1, fila.tamanho());
    }

    // TDD20 - R7: cancelar preserva a ordem da fila.
    @Test
    void cancelarDevePreservarOrdemDaFila() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Daniel", TipoUsuario.ALUNO);

        assertTrue(fila.cancelar("Bruno"));

        assertEquals(Optional.of("Carlos"), fila.proximo());
        assertEquals(Optional.of("Ana"), fila.proximo());
        assertEquals(Optional.of("Daniel"), fila.proximo());
        assertEquals(Optional.empty(), fila.proximo());
    }

    // TDD21 - R8: primeira posicao comeca em 1.
    @Test
    void primeiroUsuarioDeveTerPosicaoUm() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);

        assertEquals(1, fila.posicao("Ana"));
    }

    // TDD22 - R8: usuario inexistente possui posicao zero.
    @Test
    void usuarioInexistenteDeveTerPosicaoZero() {
        FilaReservas fila = new FilaReservas();

        assertEquals(0, fila.posicao("Ana"));

        fila.reservar("Bruno", TipoUsuario.ALUNO);

        assertEquals(0, fila.posicao("Ana"));
    }

    // TDD23 - R8: posicoes respeitam a prioridade.
    @Test
    void posicoesDevemRespeitarPrioridade() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);
        fila.reservar("Daniel", TipoUsuario.PROFESSOR);

        assertEquals(1, fila.posicao("Carlos"));
        assertEquals(2, fila.posicao("Daniel"));
        assertEquals(3, fila.posicao("Ana"));
        assertEquals(4, fila.posicao("Bruno"));

        assertEquals(4, fila.tamanho());
    }

    // TDD24 - R8: posicoes mudam apos remocoes.
    @Test
    void posicoesDevemSerAtualizadasAposRemocao() {
        FilaReservas fila = new FilaReservas();

        fila.reservar("Ana", TipoUsuario.ALUNO);
        fila.reservar("Bruno", TipoUsuario.ALUNO);
        fila.reservar("Carlos", TipoUsuario.PROFESSOR);

        assertEquals(Optional.of("Carlos"), fila.proximo());

        assertEquals(0, fila.posicao("Carlos"));
        assertEquals(1, fila.posicao("Ana"));
        assertEquals(2, fila.posicao("Bruno"));

        assertTrue(fila.cancelar("Ana"));

        assertEquals(0, fila.posicao("Ana"));
        assertEquals(1, fila.posicao("Bruno"));
    }

    // TDD25 - Reservar com usuario nulo.
    @Test
    void reservarUsuarioNuloDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.reservar(null, TipoUsuario.ALUNO));

        assertEquals(0, fila.tamanho());
    }

    // TDD26 - Reservar com usuario vazio.
    @Test
    void reservarUsuarioVazioDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.reservar("", TipoUsuario.ALUNO));

        assertEquals(0, fila.tamanho());
    }

    // TDD27 - Reservar com usuario em branco.
    @Test
    void reservarUsuarioEmBrancoDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.reservar("   ", TipoUsuario.ALUNO));

        assertEquals(0, fila.tamanho());
    }

    // TDD28 - Reservar com tipo nulo.
    @Test
    void reservarTipoNuloDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.reservar("Ana", null));

        assertEquals(0, fila.tamanho());
    }

    // TDD29 - Cancelar usuario nulo.
    @Test
    void cancelarUsuarioNuloDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.cancelar(null));
    }

    // TDD30 - Cancelar usuario vazio.
    @Test
    void cancelarUsuarioVazioDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.cancelar(""));
    }

    // TDD31 - Cancelar usuario em branco.
    @Test
    void cancelarUsuarioEmBrancoDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.cancelar("   "));
    }

    // TDD32 - Consultar posicao de usuario nulo.
    @Test
    void posicaoUsuarioNuloDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.posicao(null));
    }

    // TDD33 - Consultar posicao de usuario vazio.
    @Test
    void posicaoUsuarioVazioDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.posicao(""));
    }

    // TDD34 - Consultar posicao de usuario em branco.
    @Test
    void posicaoUsuarioEmBrancoDeveLancarExcecao() {
        FilaReservas fila = new FilaReservas();

        assertThrows(IllegalArgumentException.class,
                () -> fila.posicao("   "));
    }

}
