
package br.edu.biblioteca;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

}
