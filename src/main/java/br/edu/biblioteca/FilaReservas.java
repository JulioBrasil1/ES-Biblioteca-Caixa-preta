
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

        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException(
                    "Usuario obrigatorio");
        }

        if (tipo == null) {
            throw new IllegalArgumentException(
                    "Tipo de usuario obrigatorio");
        }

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

    // R7 - Cancelar uma reserva existente.
    public boolean cancelar(String usuario) {

        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException(
                    "Usuario obrigatorio");
        }

        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).usuario().equals(usuario)) {
                reservas.remove(i);
                return true;
            }
        }

        return false;
    }

    // R8 - Consultar a posicao do usuario.
    public int posicao(String usuario) {

        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException(
                    "Usuario obrigatorio");
        }

        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).usuario().equals(usuario)) {
                return i + 1;
            }
        }

        return 0;
    }
}
