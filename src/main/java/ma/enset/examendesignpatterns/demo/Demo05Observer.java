
package ma.enset.examendesignpatterns.demo;

import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.observer.*;

import ma.enset.examendesignpatterns.state.EnTransit;
import ma.enset.examendesignpatterns.state.Livree;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("demo05")
public class Demo05Observer implements CommandLineRunner {

    @Override
    public void run(String... args) {

        System.out.println("\n==============================================");
        System.out.println(" DEMONSTRATION 05 : OBSERVER");
        System.out.println("==============================================");

        Colis colis = new Colis("COLIS-005", 2.5);
        Expedition expedition = new Expedition(colis);

        TableauDeBord tableau = new TableauDeBord();
        ServiceInformationClient client = new ServiceInformationClient();

        System.out.println("\n[1] ABONNEMENT DES OBSERVATEURS");

        expedition.sAbonner(tableau);
        expedition.sAbonner(client);

        System.out.println("Tableau de bord abonne.");
        System.out.println("Service client abonne.");

        System.out.println("\n[2] CHANGEMENT D'ETAT");

        expedition.changerEtat(new EnTransit());

        System.out.println("\n[3] DESABONNEMENT DU SERVICE CLIENT");

        expedition.seDesabonner(client);

        System.out.println("\n[4] NOUVEAU CHANGEMENT D'ETAT");

        expedition.changerEtat(new Livree());

        System.out.println("\n==============================================");
        System.out.println(" FIN DEMONSTRATION 05");
        System.out.println("==============================================");
    }
}
