package org.example.Decorator;

public class Borda extends EstiloDecorator{
    public Borda(TipoTextual tipoTextual) {
        super(tipoTextual);
    }

    @Override
    public String exibeEstilo() {
        return tipoTextual.exibeEstilo() + ", Borda";
    }
}
