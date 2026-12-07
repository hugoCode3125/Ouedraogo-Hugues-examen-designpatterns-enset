package ma.enset.examendesignpatterns.observer;

import ma.enset.examendesignpatterns.state.EtatExpedition;

public class ServiceInformationClient
        implements ObservateurExpedition {

    @Override
    public void notifier(
            String referenceColis,
            EtatExpedition nouvelEtat) {

        System.out.println(
                "[CLIENT] Votre colis " + referenceColis
                        + " est maintenant : " + nouvelEtat.getNom()
        );
    }
}
