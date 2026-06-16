package org.example.Decorator;

public abstract class EstiloDecorator implements TipoTextual {
    protected final TipoTextual tipoTextual;

    public EstiloDecorator(TipoTextual tipoTextual) {
        this.tipoTextual = tipoTextual;
    }
}
