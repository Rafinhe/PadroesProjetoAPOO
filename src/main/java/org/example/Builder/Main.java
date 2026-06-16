package org.example.Builder;

public class Main {
    static void main() {
        Builder pacoteBuilder = new BuilderPacote();
        PacoteViagem pacoteViagem = pacoteBuilder.setAluguelCarro(true)
                .setGuiaBilingue(true)
                .build();
        System.out.println(pacoteViagem);

    }
}
