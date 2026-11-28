
package br.edu.biblioteca;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
