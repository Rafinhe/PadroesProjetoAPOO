package org.example.State;

public class VendingMachine {
    private int creditos;
    private int estoque = 1;
    private EstadoVenda estadoAtual;

    public VendingMachine() {
        if (estoque > 0) {
            estadoAtual = new EstadoSemCredito(this);
        } else {
            estadoAtual = new EstadoSemEstoque(this);
        }
    }

    public void adicionarCredito() {
        estadoAtual.adicionarCredito();
    }

    public void confirmar() {
        estadoAtual.confirmar();
    }

    public void incrementarCredito() {
        creditos++;
    }

    public int getCreditos() {
        return creditos;
    }

    public int getEstoque() {
        return estoque;
    }

    public void reduzirCredito() {
        creditos--;
    }

    public void reduzirEstoque() {
        estoque--;
    }

    public void setEstado(EstadoVenda estado) {
        this.estadoAtual = estado;
    }

    public void incrementarEstoque() {
        estoque++;
    }

    public void adicionarEstoque() {
        estadoAtual.adicionarEstoque();
    }
}