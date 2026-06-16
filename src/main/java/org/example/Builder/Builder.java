package org.example.Builder;

public interface Builder {
    Builder setSeguroSaude(boolean seguroSaude);

    Builder setAluguelCarro(boolean aluguelCarro);

    Builder setGuiaBilingue(boolean guiaBilingue);

    Builder setReservaHotel(boolean reservaHotel);

    PacoteViagem build();
}
