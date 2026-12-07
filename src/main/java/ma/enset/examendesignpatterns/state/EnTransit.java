package ma.enset.examendesignpatterns.state;

import ma.enset.examendesignpatterns.model.Expedition;

public class EnTransit implements EtatExpedition {

    @Override
    public void modifierItineraire(Expedition expedition) {
        throw new IllegalStateException(
                "Modification interdite : expédition en transit"
        );
    }

    @Override
    public void expedier(Expedition expedition) {
        throw new IllegalStateException(
                "Cette expédition est déjà en transit"
        );
    }

    @Override
    public void confirmerLivraison(Expedition expedition) {
        expedition.changerEtat(new Livree());
    }

    @Override
    public String getNom() {
        return "EN_TRANSIT";
    }
}