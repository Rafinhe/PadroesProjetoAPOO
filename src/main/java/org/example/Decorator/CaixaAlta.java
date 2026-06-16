package org.example.Decorator;

public class CaixaAlta extends EstiloDecorator {
    public CaixaAlta(TipoTextual tipoTextual) {
        super(tipoTextual);
    }

    @Override
    public String exibeEstilo() {
        return tipoTextual.exibeEstilo() + ", Caixa alta";
    }
}
