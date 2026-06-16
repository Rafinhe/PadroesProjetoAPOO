package org.example.Singleton;

public class GerenciadorConfiguracoes {
    private static GerenciadorConfiguracoes instance;
    private Idioma idioma;
    private Volume volume;
    private Fuso fuso;

    private GerenciadorConfiguracoes() {
        idioma = Idioma.PORTUGUES;
        volume = new Volume();
        fuso = Fuso.BRASILIA;
    }

    public static GerenciadorConfiguracoes getInstance() {
        if (instance == null) {
            instance = new GerenciadorConfiguracoes();
        }
        return instance;
    }

    public Idioma getIdioma() {
        return idioma;
    }

    public void setIdioma(Idioma idioma) {
        this.idioma = idioma;
    }

    public Volume getVolume() {
        return volume;
    }

    public void setVolume(Volume volume) {
        this.volume = volume;
    }

    public Fuso getFuso() {
        return fuso;
    }

    public void setFuso(Fuso fuso) {
        this.fuso = fuso;
    }
}
