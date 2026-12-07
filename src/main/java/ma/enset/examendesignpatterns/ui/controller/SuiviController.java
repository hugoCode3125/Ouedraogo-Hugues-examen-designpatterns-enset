package ma.enset.examendesignpatterns.ui.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class SuiviController {

    @FXML private ComboBox<String> expeditionCombo;
    @FXML private Label etatLabel;
    @FXML private Label messageLabel;

    @FXML private TableView<EvenementLigne> historiqueTable;

    @FXML private TableColumn<EvenementLigne, String> colDate;
    @FXML private TableColumn<EvenementLigne, String> colEvenement;
    @FXML private TableColumn<EvenementLigne, String> colEtat;

    private final ObservableList<EvenementLigne> evenements =
            FXCollections.observableArrayList();

    private String etatActuel = "EN_PREPARATION";

    @FXML
    public void initialize() {

        expeditionCombo.getItems().addAll(
                "EXP-001",
                "EXP-002",
                "EXP-003"
        );

        expeditionCombo.setOnAction(event -> selectionnerExpedition());

        colDate.setCellValueFactory(
                data -> data.getValue().dateProperty()
        );

        colEvenement.setCellValueFactory(
                data -> data.getValue().evenementProperty()
        );

        colEtat.setCellValueFactory(
                data -> data.getValue().etatProperty()
        );

        historiqueTable.setItems(evenements);
    }

    private void selectionnerExpedition() {

        if (expeditionCombo.getValue() == null) {
            return;
        }

        etatActuel = "EN_PREPARATION";

        evenements.clear();

        etatLabel.setText(etatActuel);

        messageLabel.setText(
                "Expédition sélectionnée : " + expeditionCombo.getValue()
        );
    }

    @FXML
    public void expedier() {

        if (expeditionCombo.getValue() == null) {
            messageLabel.setText("Sélectionnez une expédition.");
            return;
        }

        if (!etatActuel.equals("EN_PREPARATION")) {
            messageLabel.setText("Transition impossible.");
            return;
        }

        etatActuel = "EN_TRANSIT";

        actualiserEtat("Expédition envoyée");

    }

    @FXML
    public void confirmerLivraison() {

        if (expeditionCombo.getValue() == null) {
            messageLabel.setText("Sélectionnez une expédition.");
            return;
        }

        if (!etatActuel.equals("EN_TRANSIT")) {
            messageLabel.setText("Transition impossible.");
            return;
        }

        etatActuel = "LIVREE";

        actualiserEtat("Livraison confirmée");
    }

    private void actualiserEtat(String evenement) {

        etatLabel.setText(etatActuel);

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        );

        evenements.add(new EvenementLigne(
                date,
                evenement,
                etatActuel
        ));

        messageLabel.setText("État mis à jour.");
    }

    public static class EvenementLigne {

        private final SimpleStringProperty date;
        private final SimpleStringProperty evenement;
        private final SimpleStringProperty etat;

        public EvenementLigne(
                String date,
                String evenement,
                String etat
        ) {
            this.date = new SimpleStringProperty(date);
            this.evenement = new SimpleStringProperty(evenement);
            this.etat = new SimpleStringProperty(etat);
        }

        public SimpleStringProperty dateProperty() {
            return date;
        }

        public SimpleStringProperty evenementProperty() {
            return evenement;
        }

        public SimpleStringProperty etatProperty() {
            return etat;
        }
    }
}