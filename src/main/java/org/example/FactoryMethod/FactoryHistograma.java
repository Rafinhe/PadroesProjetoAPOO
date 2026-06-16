package org.example.FactoryMethod;

public class FactoryHistograma extends GeradorDeVisualizacao{
    @Override
    protected VisualizacaoDados criarVisualizacao() {
        System.out.println("gerando histograma");
        return new Histograma();
    }
}
