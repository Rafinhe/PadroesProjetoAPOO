package org.example.Observer;

public class Usuario implements Observador {

    @Override
    public void atualizar(String noticia) {
        System.out.println("fui notificado com "+noticia);
    }
}
