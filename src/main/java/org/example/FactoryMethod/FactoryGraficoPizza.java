package org.example.FactoryMethod;

public class FactoryGraficoPizza extends GeradorDeVisualizacao{
    @Override
    protected VisualizacaoDados criarVisualizacao() {
        System.out.println("gerando grafico de pizza");
        return new GraficoPizza();
    }
}
