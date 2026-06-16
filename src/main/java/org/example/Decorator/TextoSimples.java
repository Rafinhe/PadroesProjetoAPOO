package org.example.Decorator;

public class TextoSimples implements TipoTextual {
    @Override
    public String exibeEstilo() {
        return "Texto simples";
    }
}
