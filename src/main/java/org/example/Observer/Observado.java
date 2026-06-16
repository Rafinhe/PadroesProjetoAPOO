package org.example.Observer;

public interface Observado {
    void registrar(Observador observador);
    void remover(Observador observador);
    void notificar(String noticia);
}
