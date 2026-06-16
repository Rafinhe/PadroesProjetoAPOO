package org.example.Observer;

import java.util.ArrayList;
import java.util.List;

public class Painel implements Observado, Observador {
    private final List<Observador> observadors = new ArrayList<>();

    @Override
    public void atualizar(String noticia) {
        System.out.println("painel notificado com noticia: "+noticia);
        notificar(noticia);
    }

    @Override
    public void registrar(Observador observador) {
        observadors.add(observador);
    }

    @Override
    public void remover(Observador observador) {
        observadors.remove(observador);
    }

    @Override
    public void notificar(String noticia) {
        for (Observador observador : observadors) {
            observador.atualizar(noticia);
        }
    }
}
