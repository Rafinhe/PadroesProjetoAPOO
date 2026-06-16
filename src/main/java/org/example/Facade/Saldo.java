package org.example.Facade;

public class Saldo {
    private double saldo;

    public Saldo() {
        this.saldo = 1000.0;
    }

    public void consultarSaldo() {
        System.out.println("O saldo é: "+saldo);
    }

    public void extornarValor() {

    }
}
