
package br.edu.biblioteca;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FilaReservasTest {

    // TDD01 - R1: uma fila nova possui tamanho zero.
    @Test
    void filaNovaDeveTerTamanhoZero() {
        FilaReservas fila = new FilaReservas();

        assertEquals(0, fila.tamanho());
    }
}
