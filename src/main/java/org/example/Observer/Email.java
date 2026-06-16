package org.example.Observer;

import java.util.ArrayList;
import java.util.List;

public class Email implements Observado, Observador {
    private final List<Observador> observadores = new ArrayList<>();

    @Override
    public void atualizar(String noticia) {
        System.out.println("email notificado com noticia: "+noticia);
        notificar(noticia);
    }

    @Override
    public void registrar(Observador observador) {
        observadores.add(observador);
    }

    @Override
    public void remover(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificar(String noticia) {
        for (Observador observador : observadores) {
            observador.atualizar(noticia);
        }
    }
}
