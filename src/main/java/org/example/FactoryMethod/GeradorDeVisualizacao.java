package org.example.FactoryMethod;

public abstract class GeradorDeVisualizacao {
    protected abstract VisualizacaoDados criarVisualizacao();

    public void exibirRelatorio() {
        VisualizacaoDados visualizacaoDados = criarVisualizacao();
        System.out.println("iniciando processo de render");
        visualizacaoDados.visualizar();
    }
}
