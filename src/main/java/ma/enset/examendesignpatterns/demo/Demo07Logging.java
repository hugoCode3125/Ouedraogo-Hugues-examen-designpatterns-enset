
package ma.enset.examendesignpatterns.demo;

import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.service.ExpeditionService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo07")
public class Demo07Logging implements CommandLineRunner {

    private final ExpeditionService service;

    public Demo07Logging(ExpeditionService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n==============================================");
        System.out.println(" DEMONSTRATION 07 : LOGGING ASPECT");
        System.out.println("==============================================");

        Colis colis = new Colis("COLIS-007", 2.5);
        Expedition expedition = new Expedition(colis);

        Site casa = new Site("CAS", "Casablanca", Site.Type.DEPOT);
        Site rabat = new Site("RAB", "Rabat", Site.Type.CENTRE_TRI);

        Troncon troncon = new Troncon(
                casa, rabat, 90,
                new ma.enset.examendesignpatterns.strategy.TarifStandard()
        );

        System.out.println("\n[1] APPEL AVEC SUCCES");

        service.ajouterTroncon(expedition, troncon);

        System.out.println("\n[2] APPEL AVEC EXCEPTION");

        try {
            Expedition expeditionInvalide = new Expedition(colis);
            service.estimerCout(expeditionInvalide);
        } catch (Exception e) {
            System.out.println("Exception capturee : " + e.getMessage());
        }

        System.out.println("\n==============================================");
        System.out.println(" FIN DEMONSTRATION 07");
        System.out.println("==============================================");
    }
}
