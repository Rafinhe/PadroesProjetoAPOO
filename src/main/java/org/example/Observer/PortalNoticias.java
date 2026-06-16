package org.example.Observer;

import java.util.ArrayList;
import java.util.List;

public class PortalNoticias implements Observado {
    private List<Observador> observadors = new ArrayList<>();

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

    public void publicarNoticia(String noticia) {
        System.out.println("publicando..."+noticia);
        notificar(noticia);
    }
}
