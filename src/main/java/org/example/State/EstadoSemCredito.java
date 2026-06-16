package org.example.State;

public class EstadoSemCredito implements EstadoVenda {
    private VendingMachine contexto;

    public EstadoSemCredito(VendingMachine contexto) {
        this.contexto = contexto;
    }

    @Override
    public void adicionarCredito() {
        contexto.incrementarCredito();

        System.out.println("Crédito adicionado! Total: " +
                contexto.getCreditos());

        contexto.setEstado(new EstadoComCredito(contexto));
    }

    @Override
    public void adicionarEstoque() {
        contexto.incrementarEstoque();
    }

    @Override
    public void confirmar() {
        System.out.println("Erro: Insira créditos primeiro.");
    }
}
