package ma.enset.examendesignpatterns.observer;

import ma.enset.examendesignpatterns.state.EtatExpedition;

public class TableauDeBord implements ObservateurExpedition {

    @Override
    public void notifier(
            String referenceColis,
            EtatExpedition nouvelEtat) {

        System.out.println(
                "[TABLEAU DE BORD] Colis " + referenceColis
                        + " : " + nouvelEtat.getNom()
        );
    }
}
