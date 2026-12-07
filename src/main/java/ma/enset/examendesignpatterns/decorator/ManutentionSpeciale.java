package ma.enset.examendesignpatterns.decorator;

import ma.enset.examendesignpatterns.strategy.PolitiqueTarifaire;

public class ManutentionSpeciale extends OptionTroncon {

    public ManutentionSpeciale(PolitiqueTarifaire politique) {
        super(politique);
    }

    @Override
    public double calculer(double poidsKg, double distanceKm) {
        return politique.calculer(poidsKg, distanceKm) + 7;
    }
}
