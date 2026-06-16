package org.example.FactoryMethod;

public class FactoryGraficoBarras extends GeradorDeVisualizacao{
    @Override
    protected VisualizacaoDados criarVisualizacao() {
        System.out.println("gerando grafico de barras");
        return new GraficoBarras();
    }
}
