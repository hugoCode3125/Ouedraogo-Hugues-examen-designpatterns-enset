package ma.enset.examendesignpatterns.model;


import ma.enset.examendesignpatterns.strategy.PolitiqueTarifaire;

public class Troncon {

    private final Site depart;
    private final Site arrivee;
    private final double distanceKm;

    private PolitiqueTarifaire politiqueTarifaire;

    public Troncon(
            Site depart,
            Site arrivee,
            double distanceKm,
            PolitiqueTarifaire politiqueTarifaire) {

        this.depart = java.util.Objects.requireNonNull(depart);
        this.arrivee = java.util.Objects.requireNonNull(arrivee);

        if (!Double.isFinite(distanceKm) || distanceKm <= 0) {
            throw new IllegalArgumentException(
                    "La distance doit être strictement positive"
            );
        }

        this.distanceKm = distanceKm;

        this.politiqueTarifaire =
                java.util.Objects.requireNonNull(politiqueTarifaire);
    }

    public double calculerCout(double poidsKg) {
        return politiqueTarifaire.calculer(poidsKg, distanceKm);
    }

    public void setPolitiqueTarifaire(
            PolitiqueTarifaire politiqueTarifaire) {

        this.politiqueTarifaire =
                java.util.Objects.requireNonNull(politiqueTarifaire);
    }

    public Site getDepart() {
        return depart;
    }

    public Site getArrivee() {
        return arrivee;
    }

    public double getDistanceKm() {
        return distanceKm;
    }
}