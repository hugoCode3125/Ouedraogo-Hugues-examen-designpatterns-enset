package ma.enset.examendesignpatterns.ui.controller;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import org.springframework.stereotype.Component;

@Component
public class ExpeditionController {

    @FXML private TextField descriptionField;
    @FXML private TextField poidsField;
    @FXML private TextField departField;
    @FXML private TextField arriveeField;
    @FXML private TextField distanceField;

    @FXML private TableView<TronconLigne> tableTroncons;
    @FXML private TableColumn<TronconLigne, String> colDepart;
    @FXML private TableColumn<TronconLigne, String> colArrivee;
    @FXML private TableColumn<TronconLigne, Number> colDistance;

    @FXML private Label messageLabel;

    private final ObservableList<TronconLigne> troncons =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        colDepart.setCellValueFactory(
                data -> data.getValue().departProperty()
        );

        colArrivee.setCellValueFactory(
                data -> data.getValue().arriveeProperty()
        );

        colDistance.setCellValueFactory(
                data -> data.getValue().distanceProperty()
        );

        tableTroncons.setItems(troncons);
    }

    @FXML
    public void ajouterTroncon() {

        try {
            String depart = departField.getText().trim();
            String arrivee = arriveeField.getText().trim();
            double distance = Double.parseDouble(distanceField.getText());

            if (depart.isEmpty() || arrivee.isEmpty() || distance <= 0) {
                afficherMessage("Veuillez saisir des informations valides.");
                return;
            }

            if (!troncons.isEmpty()) {
                String derniereArrivee =
                        troncons.get(troncons.size() - 1).getArrivee();

                if (!derniereArrivee.equalsIgnoreCase(depart)) {
                    afficherMessage("Les tronçons doivent être continus.");
                    return;
                }
            }

            troncons.add(new TronconLigne(depart, arrivee, distance));

            departField.clear();
            arriveeField.clear();
            distanceField.clear();

            afficherMessage("Tronçon ajouté.");

        } catch (NumberFormatException e) {
            afficherMessage("Distance invalide.");
        }
    }

    @FXML
    public void creerExpedition() {

        try {
            String description = descriptionField.getText().trim();
            double poids = Double.parseDouble(poidsField.getText());

            if (description.isEmpty() || poids <= 0 || troncons.isEmpty()) {
                afficherMessage("Veuillez compléter les informations.");
                return;
            }

            // Connexion à ExpeditionService à réaliser ensuite.
            afficherMessage("Formulaire valide : prêt pour la création.");

        } catch (NumberFormatException e) {
            afficherMessage("Veuillez saisir un poids valide.");
        }
    }

    @FXML
    public void viderFormulaire() {
        descriptionField.clear();
        poidsField.clear();
        departField.clear();
        arriveeField.clear();
        distanceField.clear();
        troncons.clear();

        afficherMessage("");
    }

    private void afficherMessage(String message) {
        messageLabel.setText(message);
    }

    public static class TronconLigne {

        private final SimpleStringProperty depart;
        private final SimpleStringProperty arrivee;
        private final SimpleDoubleProperty distance;

        public TronconLigne(String depart, String arrivee, double distance) {
            this.depart = new SimpleStringProperty(depart);
            this.arrivee = new SimpleStringProperty(arrivee);
            this.distance = new SimpleDoubleProperty(distance);
        }

        public String getArrivee() {
            return arrivee.get();
        }

        public SimpleStringProperty departProperty() {
            return depart;
        }

        public SimpleStringProperty arriveeProperty() {
            return arrivee;
        }

        public SimpleDoubleProperty distanceProperty() {
            return distance;
        }
    }
}