package org.example.Facade;

public class PagamentoFacade {
    private Autenticacao autenticacao;
    private LogRegister logRegister;
    private Saldo saldo;
    private Validator validator;

    public PagamentoFacade() {
        this.autenticacao = new Autenticacao();
        this.logRegister = new LogRegister();
        this.saldo = new Saldo();
        this.validator = new Validator();
    }

    public void efetuarPagamento() {
        autenticacao.autenticarGateway();
        saldo.consultarSaldo();
        validator.validaFraude();
        logRegister.registrarLog();
    }

    public void cancelarPagamento() {
        autenticacao.autenticarGateway();
        validator.validaFraude();
        saldo.consultarSaldo();
        saldo.extornarValor();
        logRegister.registrarLog();
    }
}
