package org.example.Builder;

public class PacoteViagem {
    private final boolean seguroSaude;
    private final boolean aluguelCarro;
    private final boolean guiaBilingue;
    private final boolean reservaHotel;

    protected PacoteViagem(BuilderPacote builder) {
        this.seguroSaude = builder.seguroSaude;
        this.aluguelCarro = builder.aluguelCarro;
        this.guiaBilingue = builder.guiaBilingue;
        this.reservaHotel = builder.reservaHotel;
    }

    public boolean isSeguroSaude() {
        return seguroSaude;
    }

    public boolean isAluguelCarro() {
        return aluguelCarro;
    }

    public boolean isGuiaBilingue() {
        return guiaBilingue;
    }

    public boolean isReservaHotel() {
        return reservaHotel;
    }

    @Override
    public String toString() {
        return "PacoteViagem{" +
                "seguroSaude=" + seguroSaude +
                ", aluguelCarro=" + aluguelCarro +
                ", guiaBilingue=" + guiaBilingue +
                ", reservaHotel=" + reservaHotel +
                '}';
    }
}
