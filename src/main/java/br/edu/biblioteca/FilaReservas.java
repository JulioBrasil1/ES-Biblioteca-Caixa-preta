
package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private static final int CAPACIDADE_MAXIMA = 5;

    private record Reserva(String usuario, TipoUsuario tipo) {
    }

    private final List<Reserva> reservas = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {

        // R4 - Visitantes nao podem reservar.
        if (tipo == TipoUsuario.VISITANTE) {
            throw new IllegalStateException(
                    "Visitantes nao podem reservar");
        }

        // R5 - Impedir reservas duplicadas.
        for (Reserva reserva : reservas) {
            if (reserva.usuario().equals(usuario)) {
                throw new IllegalStateException(
                        "Usuario ja possui reserva");
            }
        }

        // R6 - Respeitar a capacidade maxima.
        if (reservas.size() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException(
                    "Fila de reservas cheia");
        }

        Reserva novaReserva = new Reserva(usuario, tipo);

        if (tipo == TipoUsuario.PROFESSOR) {
            int indice = 0;

            while (indice < reservas.size()
                    && reservas.get(indice).tipo() == TipoUsuario.PROFESSOR) {
                indice++;
            }

            reservas.add(indice, novaReserva);
        } else {
            reservas.add(novaReserva);
        }
    }

    public int tamanho() {
        return reservas.size();
    }

    public Optional<String> proximo() {
        if (reservas.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(reservas.remove(0).usuario());
    }
}
