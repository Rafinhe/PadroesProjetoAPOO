package org.example.Builder;

public class BuilderPacote implements Builder {
    protected boolean seguroSaude;
    protected boolean aluguelCarro;
    protected boolean guiaBilingue;
    protected boolean reservaHotel;

    public Builder setSeguroSaude(boolean seguroSaude) {
        this.seguroSaude = seguroSaude;
        return this;
    }

    public Builder setAluguelCarro(boolean aluguelCarro) {
        this.aluguelCarro = aluguelCarro;
        return this;
    }

    public Builder setGuiaBilingue(boolean guiaBilingue) {
        this.guiaBilingue = guiaBilingue;
        return this;
    }

    public Builder setReservaHotel(boolean reservaHotel) {
        this.reservaHotel = reservaHotel;
        return this;
    }

    public PacoteViagem build() {
        return new PacoteViagem(this);
    }
}
