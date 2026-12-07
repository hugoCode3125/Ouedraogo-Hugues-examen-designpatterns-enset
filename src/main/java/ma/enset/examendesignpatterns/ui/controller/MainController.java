package ma.enset.examendesignpatterns.ui.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class MainController {

    private final ApplicationContext context;

    @FXML
    private StackPane contentArea;

    public MainController(ApplicationContext context) {
        this.context = context;
    }

    @FXML
    public void initialize() {
        afficherDashboard();
    }

    private void chargerVue(String fichier) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/" + fichier + ".fxml")
            );

            loader.setControllerFactory(context::getBean);

            Parent vue = loader.load();

            contentArea.getChildren().setAll(vue);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void afficherDashboard() {
        chargerVue("dashboard");
    }

    @FXML
    public void afficherExpeditions() {
        chargerVue("expeditions");
    }

    @FXML
    public void afficherTarification() {
        chargerVue("tarification");
    }

    @FXML
    public void afficherSuivi() {
        chargerVue("suivi");
    }

    @FXML
    public void afficherJournal() {
        chargerVue("journal");
    }
}