package ma.enset.examendesignpatterns.state;

import ma.enset.examendesignpatterns.model.Expedition;

public class EnPreparation implements EtatExpedition {

    @Override
    public void modifierItineraire(Expedition expedition) {
        // Autorisé : la modification est réalisée par Expedition
    }

    @Override
    public void expedier(Expedition expedition) {

        if (!expedition.itineraireValide()) {
            throw new IllegalStateException(
                    "Impossible d'expédier : itinéraire invalide"
            );
        }

        expedition.changerEtat(new EnTransit());
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException(
                "Impossible de livrer une expédition en préparation"
        );
    }

    @Override
    public String getNom() {
        return "EN_PREPARATION";
    }
}