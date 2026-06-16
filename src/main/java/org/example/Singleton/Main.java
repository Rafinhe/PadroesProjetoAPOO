package org.example.Singleton;

public class Main {
    static void main() {
        System.out.println(GerenciadorConfiguracoes.getInstance().getIdioma());
        GerenciadorConfiguracoes.getInstance().setIdioma(Idioma.INGLES);
        System.out.println(GerenciadorConfiguracoes.getInstance().getIdioma());
    }
}
