package org.example.Facade;

public class Main {
    static void main() {
        PagamentoFacade pagamentoFacade = new PagamentoFacade();

        pagamentoFacade.efetuarPagamento();
        pagamentoFacade.cancelarPagamento();
    }
}
