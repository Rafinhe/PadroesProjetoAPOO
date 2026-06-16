package org.example.Decorator;

public class Negrito extends EstiloDecorator {
    public Negrito(TipoTextual tipoTextual) {
        super(tipoTextual);
    }

    @Override
    public String exibeEstilo() {
        return tipoTextual.exibeEstilo() + ", Negrito";
    }
}
