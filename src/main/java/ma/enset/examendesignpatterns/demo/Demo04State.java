
package ma.enset.examendesignpatterns.demo;

import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.security.UserContext;
import ma.enset.examendesignpatterns.service.ExpeditionService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo04")
public class Demo04State implements CommandLineRunner {

    private final ExpeditionService service;

    public Demo04State(ExpeditionService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n==============================================");
        System.out.println(" DEMONSTRATION 04 : STATE");
        System.out.println("==============================================");

        Colis colis = new Colis("COLIS-004", 2.5);

        Site casa = new Site("CAS", "Casablanca", Site.Type.DEPOT);
        Site rabat = new Site("RAB", "Rabat", Site.Type.CENTRE_TRI);

        Expedition expedition = new Expedition(colis);

        expedition.ajouterTroncon(
                new Troncon(casa, rabat, 90, new ma.enset.examendesignpatterns.strategy.TarifStandard())
        );

        System.out.println("\n[1] ETAT INITIAL");
        System.out.println(expedition.getEtat().getNom());

        System.out.println("\n[2] TENTATIVE DE LIVRAISON AVANT EXPEDITION");

        try {
            expedition.confirmerLivraison();
        } catch (Exception e) {
            System.out.println("Operation refusee : " + e.getMessage());
        }

        System.out.println("Etat actuel : " + expedition.getEtat().getNom());

        System.out.println("\n[3] EXPEDITION");

        UserContext.setRole("AGENT");

        try {
            service.expedier(expedition);
            System.out.println("Expedition effectuee.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Etat actuel : " + expedition.getEtat().getNom());

        System.out.println("\n[4] CONFIRMATION DE LIVRAISON");

        try {
            service.confirmerLivraison(expedition);
            System.out.println("Livraison confirmee.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Etat final : " + expedition.getEtat().getNom());

        UserContext.clear();

        System.out.println("\n==============================================");
        System.out.println(" FIN DEMONSTRATION 04");
        System.out.println("==============================================");
    }
}
