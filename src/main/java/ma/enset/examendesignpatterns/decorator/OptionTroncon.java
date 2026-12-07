package ma.enset.examendesignpatterns.decorator;


import ma.enset.examendesignpatterns.strategy.PolitiqueTarifaire;

public abstract class OptionTroncon implements PolitiqueTarifaire {

    protected final PolitiqueTarifaire politique;

    public OptionTroncon(PolitiqueTarifaire politique) {
        this.politique = java.util.Objects.requireNonNull(politique);
    }
}
