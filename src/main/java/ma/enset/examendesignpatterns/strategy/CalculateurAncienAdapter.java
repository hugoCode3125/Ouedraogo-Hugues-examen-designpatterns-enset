package ma.enset.examendesignpatterns.strategy;


import ma.enset.examendesignpatterns.adapter.AncienCalculateur;

public class CalculateurAncienAdapter implements PolitiqueTarifaire {

    private final AncienCalculateur ancienCalculateur;

    public CalculateurAncienAdapter(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public double calculer(double poidsKg, double distanceKm) {

        int poidsGrammes = (int) Math.round(poidsKg * 1000);

        int prixCentimes = ancienCalculateur.prixCentimes(
                poidsGrammes,
                distanceKm
        );

        return prixCentimes / 100.0;
    }
}