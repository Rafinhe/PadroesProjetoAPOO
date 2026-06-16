package org.example.Decorator;

public class Main {
    static void main() {
        TipoTextual tipoTextual = new Borda(new CaixaAlta(new TextoSimples()));
        System.out.println(tipoTextual.exibeEstilo());
    }
}
