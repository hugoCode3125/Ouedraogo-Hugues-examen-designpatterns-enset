package ma.enset.examendesignpatterns.observer;

import ma.enset.examendesignpatterns.state.EtatExpedition;

public interface ObservateurExpedition {

    void notifier(String referenceColis, EtatExpedition nouvelEtat);
}
