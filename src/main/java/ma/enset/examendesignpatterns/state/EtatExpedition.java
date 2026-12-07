package ma.enset.examendesignpatterns.state;

import ma.enset.examendesignpatterns.model.Expedition;

public interface EtatExpedition {

    void modifierItineraire(Expedition expedition);

    void expedier(Expedition expedition);

    void confirmerLivraison(Expedition expedition);

    String getNom();
}