package ma.enset.examendesignpatterns.decorator;


import ma.enset.examendesignpatterns.strategy.PolitiqueTarifaire;

public class SuiviRenforce extends OptionTroncon {

    public SuiviRenforce(PolitiqueTarifaire politique) {
        super(politique);
    }

    @Override
    public double calculer(double poidsKg, double distanceKm) {
        return politique.calculer(poidsKg, distanceKm) + 3;
    }
}