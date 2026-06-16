package org.example.State;

public class EstadoSemEstoque implements EstadoVenda {
    private VendingMachine contexto;

    public EstadoSemEstoque(VendingMachine contexto) {
        this.contexto = contexto;
    }

    @Override
    public void adicionarCredito() {
        contexto.incrementarCredito();
        System.out.println("Máquina sem estoque.");
    }

    @Override
    public void adicionarEstoque() {
        if (contexto.getCreditos() > 0) {
            contexto.setEstado(new EstadoComCredito(contexto));
        } else {
            contexto.setEstado(new EstadoSemCredito(contexto));
        }
    }

    @Override
    public void confirmar() {
        System.out.println("Máquina sem estoque.");
    }
}
