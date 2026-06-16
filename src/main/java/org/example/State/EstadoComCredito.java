package org.example.State;

public class EstadoComCredito implements EstadoVenda {
    private VendingMachine contexto;

    public EstadoComCredito(VendingMachine contexto) {
        this.contexto = contexto;
    }

    @Override
    public void adicionarCredito() {
        contexto.incrementarCredito();

        System.out.println("Crédito adicionado! Total: " +
                contexto.getCreditos());
    }

    @Override
    public void adicionarEstoque() {
        contexto.incrementarEstoque();
    }

    @Override
    public void confirmar() {
        contexto.reduzirCredito();
        contexto.reduzirEstoque();

        System.out.println("Produto liberado!");

        if (contexto.getEstoque() == 0) {
            contexto.setEstado(new EstadoSemEstoque(contexto));
        } else if (contexto.getCreditos() == 0) {
            contexto.setEstado(new EstadoSemCredito(contexto));
        }
    }
}
