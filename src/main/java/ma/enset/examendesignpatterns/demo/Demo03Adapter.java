
package ma.enset.examendesignpatterns.demo;

import ma.enset.examendesignpatterns.adapter.AncienCalculateur;
import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.strategy.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo03")
public class Demo03Adapter implements CommandLineRunner {

    @Override
    public void run(String... args) {

        System.out.println("\n==============================================");
        System.out.println(" DEMONSTRATION 03 : ADAPTER");
        System.out.println("==============================================");

        Colis colis = new Colis("COLIS-003", 2.5);

        Site casablanca = new Site("CAS", "Casablanca", Site.Type.DEPOT);
        Site rabat = new Site("RAB", "Rabat", Site.Type.CENTRE_TRI);

        System.out.println("\n[1] CREATION DE L'ANCIEN CALCULATEUR");

        AncienCalculateur ancien = new AncienCalculateur();

        System.out.println("\n[2] ADAPTATION");

        PolitiqueTarifaire adaptateur =
                new CalculateurAncienAdapter(ancien);

        System.out.println("\n[3] UTILISATION DANS UN TRONCON");

        Troncon troncon = new Troncon(
                casablanca, rabat, 90, adaptateur
        );

        System.out.println("Poids du colis : " + colis.getPoids() + " kg");
        System.out.println("Distance : 90 km");
        System.out.println("Cout adapte : " +
                troncon.calculerCout(colis.getPoids()) + " DH");

        System.out.println("\n==============================================");
        System.out.println(" FIN DEMONSTRATION 03");
        System.out.println("==============================================");
    }
}
