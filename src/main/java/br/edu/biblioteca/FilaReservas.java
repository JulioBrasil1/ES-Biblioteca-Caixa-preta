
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

        validarUsuario(usuario);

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
        if (buscarIndice(usuario) != -1) {
            throw new IllegalStateException(
                    "Usuario ja possui reserva");
        }

        // R6 - Respeitar a capacidade maxima.
        if (reservas.size() >= CAPACIDADE_MAXIMA) {
            throw new IllegalStateException(
                    "Fila de reservas cheia");
        }

        Reserva novaReserva = new Reserva(usuario, tipo);

        // R3 - Professores possuem prioridade.
        if (tipo == TipoUsuario.PROFESSOR) {
            int indice = 0;

            while (indice < reservas.size()
                    && reservas.get(indice).tipo() == TipoUsuario.PROFESSOR) {
                indice++;
            }

            reservas.add(indice, novaReserva);
        } else {
            // R2 - Alunos seguem a ordem de chegada.
            reservas.add(novaReserva);
        }
    }

    // R1 - Consultar o tamanho da fila.
    public int tamanho() {
        return reservas.size();
    }

    // R1 e R2 - Remover e retornar o primeiro usuario.
    public Optional<String> proximo() {
        if (reservas.isEmpty()) {
            return Optional.empty();
        }

        return Optional.of(reservas.remove(0).usuario());
    }

    // R7 - Cancelar uma reserva existente.
    public boolean cancelar(String usuario) {
        validarUsuario(usuario);

        int indice = buscarIndice(usuario);

        if (indice == -1) {
            return false;
        }

        reservas.remove(indice);
        return true;
    }

    // R8 - Consultar a posicao do usuario.
    public int posicao(String usuario) {
        validarUsuario(usuario);

        return buscarIndice(usuario) + 1;
    }

    // Validacao compartilhada pelos metodos publicos.
    private void validarUsuario(String usuario) {
        if (usuario == null || usuario.isBlank()) {
            throw new IllegalArgumentException(
                    "Usuario obrigatorio");
        }
    }

    // Retorna o indice do usuario ou -1 quando inexistente.
    private int buscarIndice(String usuario) {
        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).usuario().equals(usuario)) {
                return i;
            }
        }

        return -1;
    }
}
