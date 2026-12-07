package ma.enset.examendesignpatterns.service;
import ma.enset.examendesignpatterns.model.Expedition;
import ma.enset.examendesignpatterns.model.Troncon;
import org.springframework.stereotype.Service;

@Service
public class ExpeditionService {

    public void ajouterTroncon(
            Expedition expedition,
            Troncon troncon) {

        expedition.ajouterTroncon(troncon);
    }

    public double estimerCout(Expedition expedition) {
        return expedition.estimerCout();
    }

    public void expedier(Expedition expedition) {
        expedition.expedier();
    }

    public void confirmerLivraison(Expedition expedition) {
        expedition.confirmerLivraison();
    }
}
