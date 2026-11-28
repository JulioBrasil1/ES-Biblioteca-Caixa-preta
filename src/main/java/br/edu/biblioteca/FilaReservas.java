
package br.edu.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FilaReservas {

    private record Reserva(String usuario, TipoUsuario tipo) {
    }

    private final List<Reserva> reservas = new ArrayList<>();

    public void reservar(String usuario, TipoUsuario tipo) {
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
