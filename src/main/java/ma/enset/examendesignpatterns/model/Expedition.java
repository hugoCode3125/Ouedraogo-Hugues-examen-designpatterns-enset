package ma.enset.examendesignpatterns.model;

import ma.enset.examendesignpatterns.observer.ObservateurExpedition;
import ma.enset.examendesignpatterns.state.EnPreparation;
import ma.enset.examendesignpatterns.state.EtatExpedition;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Expedition {

    private final Colis colis;

    private final List<Troncon> itineraire = new ArrayList<>();

    private final List<ObservateurExpedition> observateurs =
            new CopyOnWriteArrayList<>();

    private EtatExpedition etat = new EnPreparation();

    public Expedition(Colis colis) {
        this.colis = java.util.Objects.requireNonNull(colis);
    }

    // Ajouter un tronçon à l'itinéraire
    public void ajouterTroncon(Troncon troncon) {

        etat.modifierItineraire(this);

        java.util.Objects.requireNonNull(troncon);

        if (!itineraire.isEmpty()) {

            Site dernierSite =
                    itineraire.get(itineraire.size() - 1).getArrivee();

            if (!dernierSite.getCode().equals(
                    troncon.getDepart().getCode())) {

                throw new IllegalArgumentException(
                        "Itinéraire discontinu : le départ du nouveau "
                                + "tronçon doit correspondre à l'arrivée "
                                + "du précédent"
                );
            }
        }

        itineraire.add(troncon);
    }

    // Vérification de l'itinéraire
    public boolean itineraireValide() {

        if (itineraire.isEmpty()) {
            return false;
        }

        for (int i = 0; i < itineraire.size() - 1; i++) {

            Site arrivee = itineraire.get(i).getArrivee();
            Site departSuivant = itineraire.get(i + 1).getDepart();

            if (!arrivee.getCode().equals(departSuivant.getCode())) {
                return false;
            }
        }

        return true;
    }

    // Calcul du coût de tous les tronçons et options
    public double estimerCout() {

        if (!itineraireValide()) {
            throw new IllegalStateException(
                    "Impossible d'estimer : itinéraire invalide"
            );
        }

        BigDecimal total = BigDecimal.ZERO;

        for (Troncon troncon : itineraire) {

            double cout = troncon.calculerCout(colis.getPoids());

            total = total.add(BigDecimal.valueOf(cout));
        }

        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }


    public void sAbonner(ObservateurExpedition observateur) {
        if (!observateurs.contains(observateur)) {
            observateurs.add(
                    java.util.Objects.requireNonNull(observateur)
            );
        }
    }

    public void seDesabonner(ObservateurExpedition observateur) {
        observateurs.remove(observateur);
    }

    // Pattern State : transition
    public void changerEtat(EtatExpedition nouvelEtat) {

        this.etat = java.util.Objects.requireNonNull(nouvelEtat);

        // Notification uniquement après une transition réussie
        for (ObservateurExpedition observateur : observateurs) {
            observateur.notifier(colis.getReference(), etat);
        }
    }

    // Opérations de changement d'état
    public void expedier() {
        etat.expedier(this);
    }

    public void confirmerLivraison() {
        etat.confirmerLivraison(this);
    }

    public EtatExpedition getEtat() {
        return etat;
    }

    public Colis getColis() {
        return colis;
    }

    public List<Troncon> getItineraire() {
        return List.copyOf(itineraire);
    }
}
