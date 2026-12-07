
package ma.enset.examendesignpatterns;

import ma.enset.examendesignpatterns.service.ExpeditionService;
import ma.enset.examendesignpatterns.model.*;
import ma.enset.examendesignpatterns.strategy.*;
import ma.enset.examendesignpatterns.adapter.*;
import ma.enset.examendesignpatterns.decorator.*;
import ma.enset.examendesignpatterns.observer.*;
import ma.enset.examendesignpatterns.security.UserContext;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("terminal-test")
public class TestApplicationRunner implements CommandLineRunner {

    private final ExpeditionService service;

    private int passed = 0;
    private int failed = 0;

    public TestApplicationRunner(ExpeditionService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {

        afficherTitre("SUITE AUTOMATISEE DE TESTS");
        System.out.println("Application : Gestion des expeditions");
        System.out.println("Environnement : Spring Boot");
        System.out.println("Mode : Demonstration terminal");

        Colis colis = new Colis("COLIS-001", 2.5);

        Site casablanca = new Site(
                "CAS", "Casablanca", Site.Type.DEPOT
        );

        Site rabat = new Site(
                "RAB", "Rabat", Site.Type.CENTRE_TRI
        );

        Expedition expedition = new Expedition(colis);

        // TEST 01 : CREATION
        executer("TEST 01 - CREATION D'UNE EXPEDITION", () -> {

            service.ajouterTroncon(
                    expedition,
                    new Troncon(
                            casablanca,
                            rabat,
                            90,
                            new TarifStandard()
                    )
            );

            verifier(expedition.itineraireValide(),
                    "L'itineraire doit etre valide");

            System.out.println("Reference : "
                    + colis.getReference());

            System.out.println("Poids : "
                    + colis.getPoids() + " kg");

            System.out.println("Itineraire : Casablanca -> Rabat");

            System.out.println("Nombre de troncons : "
                    + expedition.getItineraire().size());
        });

        // TEST 02 : STRATEGY
        executer("TEST 02 - STRATEGY : POLITIQUES TARIFAIRES", () -> {

            PolitiqueTarifaire standard = new TarifStandard();
            PolitiqueTarifaire express = new TarifExpress();

            double prixStandard = standard.calculer(2.5, 90);
            double prixExpress = express.calculer(2.5, 90);

            verifier(prixStandard > 0, "Tarif standard positif");
            verifier(prixExpress > 0, "Tarif express positif");

            System.out.println("Tarif Standard : "
                    + prixStandard + " DH");

            System.out.println("Tarif Express : "
                    + prixExpress + " DH");
        });

        // TEST 03 : ADAPTER
        executer("TEST 03 - ADAPTER : ANCIEN CALCULATEUR", () -> {

            PolitiqueTarifaire adapter =
                    new CalculateurAncienAdapter(
                            new AncienCalculateur()
                    );

            double resultat = adapter.calculer(2.5, 90);

            verifier(resultat > 0,
                    "Le calculateur adapte doit retourner un tarif positif");

            System.out.println("Ancien calculateur adapte avec succes.");
            System.out.println("Tarif obtenu : " + resultat + " DH");
        });

        // TEST 04 : DECORATOR
        executer("TEST 04 - DECORATOR : OPTIONS SUPPLEMENTAIRES", () -> {

            PolitiqueTarifaire standard = new TarifStandard();

            PolitiqueTarifaire suivi =
                    new SuiviRenforce(standard);

            PolitiqueTarifaire manutention =
                    new ManutentionSpeciale(standard);

            PolitiqueTarifaire cumul =
                    new ManutentionSpeciale(
                            new SuiviRenforce(standard)
                    );

            double prixBase = standard.calculer(2.5, 90);
            double prixSuivi = suivi.calculer(2.5, 90);
            double prixManutention = manutention.calculer(2.5, 90);
            double prixCumul = cumul.calculer(2.5, 90);

            verifier(prixSuivi > prixBase,
                    "Le suivi doit augmenter le prix");

            verifier(prixManutention > prixBase,
                    "La manutention doit augmenter le prix");

            verifier(prixCumul > prixSuivi
                            && prixCumul > prixManutention,
                    "Le cumul des options doit augmenter le prix");

            System.out.println("Prix de base : " + prixBase + " DH");
            System.out.println("Avec suivi : " + prixSuivi + " DH");
            System.out.println("Avec manutention : "
                    + prixManutention + " DH");
            System.out.println("Avec les deux options : "
                    + prixCumul + " DH");
        });

        // TEST 05 : STATE
        executer("TEST 05 - STATE : CYCLE DE VIE", () -> {

            System.out.println("Etat initial : "
                    + expedition.getEtat().getNom());

            UserContext.setRole("AGENT");

            service.expedier(expedition);

            System.out.println("Apres expedition : "
                    + expedition.getEtat().getNom());

            verifier(
                    "EN_TRANSIT".equalsIgnoreCase(
                            expedition.getEtat().getNom()),
                    "L'expedition doit passer en transit"
            );

            service.confirmerLivraison(expedition);

            System.out.println("Apres livraison : "
                    + expedition.getEtat().getNom());

            verifier(
                    "LIVREE".equalsIgnoreCase(
                            expedition.getEtat().getNom()),
                    "L'expedition doit etre livree"
            );

        });

        // TEST 06 : OBSERVER
        executer("TEST 06 - OBSERVER : NOTIFICATIONS", () -> {

            Expedition testObserver =
                    new Expedition(new Colis("COLIS-OBS", 1.0));

            testObserver.sAbonner(new TableauDeBord());
            testObserver.sAbonner(new ServiceInformationClient());

            System.out.println("Observateurs abonnes : 2");

            testObserver.expedier();

            System.out.println("Transition effectuee.");
            System.out.println("Verifier les notifications ci-dessus.");
        });

        // TEST 07 : LOGGING AOP
        executer("TEST 07 - AOP : JOURNALISATION", () -> {

            Expedition testLog =
                    new Expedition(new Colis("COLIS-LOG", 1.0));

            service.estimerCout(testLog);
        });

        // TEST 08 : SECURITY
        executer("TEST 08 - SECURITY ASPECT : CONTROLE DES ROLES", () -> {

            Expedition testSecurity =
                    new Expedition(new Colis("COLIS-SEC", 1.0));

            UserContext.setRole("CLIENT");

            boolean accesRefuse = false;

            try {
                service.expedier(testSecurity);
            } catch (SecurityException e) {
                accesRefuse = true;
                System.out.println("Acces refuse : " + e.getMessage());
            } finally {
                UserContext.clear();
            }

            verifier(accesRefuse,
                    "Un CLIENT ne doit pas pouvoir expedier");

            UserContext.setRole("AGENT");

            try {
                service.expedier(testSecurity);

                verifier(true,
                        "Un AGENT doit pouvoir expedier");
            } finally {
                UserContext.clear();
            }
        });

        // TEST 09 : VALIDATION METIER
        executer("TEST 09 - VALIDATION DES REGLES METIER", () -> {

            Expedition testInvalide =
                    new Expedition(new Colis("COLIS-ERR", 1.0));

            boolean erreurDetectee = false;

            try {
                service.estimerCout(testInvalide);
            } catch (IllegalStateException e) {
                erreurDetectee = true;
                System.out.println("Erreur detectee : "
                        + e.getMessage());
            }

            verifier(erreurDetectee,
                    "Un itineraire vide ne doit pas etre facture");
        });

        // BILAN
        afficherTitre("BILAN FINAL");

        System.out.println("Tests reussis : " + passed);
        System.out.println("Tests echoues : " + failed);
        System.out.println("Total : " + (passed + failed));

        if (failed == 0) {
            System.out.println("\nTOUS LES TESTS SONT VALIDES.");
        } else {
            System.out.println("\nCERTAINS TESTS NECESSITENT UNE CORRECTION.");
        }

        UserContext.clear();
    }

    private void executer(String titre, Runnable test) {

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println(" " + titre);
        System.out.println("==================================================");

        try {
            test.run();
            passed++;
            System.out.println("\n[PASS] TEST REUSSI");
        } catch (Throwable e) {
            failed++;
            System.out.println("\n[FAIL] TEST ECHOUE");
            System.out.println("Cause : " + e.getMessage());
            e.printStackTrace(System.out);
        }

        System.out.println("--------------------------------------------------");
        System.out.println("FIN DE LA SECTION");
        System.out.println("--------------------------------------------------");
    }

    private void verifier(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }

        System.out.println("[OK] " + message);
    }

    private void afficherTitre(String titre) {
        System.out.println("\n");
        System.out.println("##################################################");
        System.out.println("       " + titre);
        System.out.println("##################################################");
    }
}
