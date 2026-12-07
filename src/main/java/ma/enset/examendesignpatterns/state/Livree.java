package ma.enset.examendesignpatterns.state;

import ma.enset.examendesignpatterns.model.Expedition;

public class Livree implements EtatExpedition {

    @Override
    public void modifierItineraire(Expedition expedition) {
        throw new IllegalStateException(
                "Une expédition livrée ne peut plus être modifiée"
        );
    }

    @Override
    public void expedier(Expedition expedition) {
        throw new IllegalStateException(
                "Une expédition déjà livrée ne peut pas être expédiée"
        );
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        throw new IllegalStateException(
                "La livraison est déjà confirmée"
        );
    }

    @Override
    public String getNom() {
        return "LIVREE";
    }
}
