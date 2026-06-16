package org.example.FactoryMethod;


public class Main {
    static void main() {
        GeradorDeVisualizacao geradorDeVisualizacao = new FactoryGraficoBarras();
        geradorDeVisualizacao.exibirRelatorio();
    }
}
