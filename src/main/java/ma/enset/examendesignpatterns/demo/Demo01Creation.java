
package ma.enset.examendesignpatterns.demo;

import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.service.ExpeditionService;
import ma.enset.examendesignpatterns.strategy.TarifStandard;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo01")
public class Demo01Creation implements CommandLineRunner {

    private final ExpeditionService expeditionService;

    public Demo01Creation(ExpeditionService expeditionService) {
        this.expeditionService = expeditionService;
    }

    @Override
    public void run(String... args){

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("       DEMONSTRATION 01 : CREATION EXPEDITION");
        System.out.println("==================================================");

        // 1. Création du colis
        Colis colis = new Colis("COLIS-001", 2.5);

        System.out.println("\n[1] CREATION DU COLIS");
        System.out.println("Reference : " + colis.getReference());
        System.out.println("Poids     : " + colis.getPoids() + " kg");

        // 2. Création des sites
        System.out.println("\n[2] CREATION DES SITES");

        Site casablanca = new Site("CAS", "Casablanca", Site.Type.DEPOT);
        Site rabat = new Site("RAB", "Rabat", Site.Type.CENTRE_TRI);
        Site tanger = new Site("TAN", "Tanger", Site.Type.POINT_RELAIS);

        System.out.println("Site 1 : Casablanca");
        System.out.println("Site 2 : Rabat");
        System.out.println("Site 3 : Tanger");

        // 3. Création de l'expédition
        System.out.println("\n[3] CREATION DE L'EXPEDITION");

        Expedition expedition = new Expedition(colis);

        System.out.println("Expedition creee avec succes.");

        // 4. Construction de l'itinéraire
        System.out.println("\n[4] CONSTRUCTION DE L'ITINERAIRE");

        TarifStandard tarif = new TarifStandard();

        Troncon troncon1 = new Troncon(casablanca, rabat, 90, tarif);
        Troncon troncon2 = new Troncon(rabat, tanger, 250, tarif);

        expeditionService.ajouterTroncon(expedition, troncon1);
        expeditionService.ajouterTroncon(expedition, troncon2);

        System.out.println("Troncon 1 : Casablanca -> Rabat (90 km)");
        System.out.println("Troncon 2 : Rabat -> Tanger (250 km)");

        // 5. Vérification
        System.out.println("\n[5] VERIFICATION");

        System.out.println("Nombre de troncons : "
                + expedition.getItineraire().size());

        System.out.println("Itineraire valide : "
                + expedition.itineraireValide());

        System.out.println("Etat initial : "
                + expedition.getEtat().getNom());

        System.out.println("\n==================================================");
        System.out.println("       FIN DEMONSTRATION 01");
        System.out.println("==================================================");
    }
}
