
package ma.enset.examendesignpatterns.demo;

import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.strategy.*;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo02")
public class Demo02Strategy implements CommandLineRunner {

    @Override
    public void run(String... args) {

        System.out.println("\n==============================================");
        System.out.println(" DEMONSTRATION 02 : STRATEGY");
        System.out.println("==============================================");

        Colis colis = new Colis("COLIS-002", 2.5);

        Site casablanca = new Site("CAS", "Casablanca", Site.Type.DEPOT);
        Site rabat = new Site("RAB", "Rabat", Site.Type.CENTRE_TRI);

        TarifStandard standard = new TarifStandard();
        TarifExpress express = new TarifExpress();

        Troncon troncon = new Troncon(casablanca, rabat, 90, standard);

        System.out.println("\n[1] POLITIQUE STANDARD");
        System.out.println("Cout : " +
                troncon.calculerCout(colis.getPoids()) + " DH");

        System.out.println("\n[2] REMPLACEMENT PAR LA POLITIQUE EXPRESS");

        troncon.setPolitiqueTarifaire(express);

        System.out.println("Cout : " +
                troncon.calculerCout(colis.getPoids()) + " DH");

        System.out.println("\n==============================================");
        System.out.println(" FIN DEMONSTRATION 02");
        System.out.println("==============================================");
    }
}
