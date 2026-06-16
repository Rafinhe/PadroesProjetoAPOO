package org.example.State;

public class Main {
    static void main() {
        VendingMachine vendingMachine = new VendingMachine();

        vendingMachine.adicionarCredito();
        vendingMachine.adicionarCredito();
        vendingMachine.confirmar();
        vendingMachine.confirmar();
        vendingMachine.confirmar();
        vendingMachine.adicionarCredito();
        vendingMachine.adicionarEstoque();
        vendingMachine.confirmar();
    }
}
