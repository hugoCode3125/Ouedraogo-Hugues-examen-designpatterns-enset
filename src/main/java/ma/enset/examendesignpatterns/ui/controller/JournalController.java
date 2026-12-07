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
public class JournalController {

    @FXML private ComboBox<String> roleCombo;
    @FXML private Label securityMessage;

    @FXML private TableView<JournalLigne> journalTable;

    @FXML private TableColumn<JournalLigne, String> colDate;
    @FXML private TableColumn<JournalLigne, String> colOperation;
    @FXML private TableColumn<JournalLigne, String> colUtilisateur;
    @FXML private TableColumn<JournalLigne, String> colResultat;

    private String roleActuel = "AGENT";

    private final ObservableList<JournalLigne> journal =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        roleCombo.getItems().addAll("AGENT", "CLIENT");

        roleCombo.setValue(roleActuel);

        colDate.setCellValueFactory(
                data -> data.getValue().dateProperty()
        );

        colOperation.setCellValueFactory(
                data -> data.getValue().operationProperty()
        );

        colUtilisateur.setCellValueFactory(
                data -> data.getValue().utilisateurProperty()
        );

        colResultat.setCellValueFactory(
                data -> data.getValue().resultatProperty()
        );

        journalTable.setItems(journal);
    }

    @FXML
    public void changerRole() {

        roleActuel = roleCombo.getValue();

        securityMessage.setText(
                "Rôle courant : " + roleActuel
        );

        ajouterJournal(
                "Changement de rôle",
                roleActuel,
                "SUCCES"
        );
    }

    @FXML
    public void testerAcces() {

        if ("AGENT".equals(roleActuel)) {

            securityMessage.setText(
                    "Accès autorisé : rôle AGENT."
            );

            ajouterJournal(
                    "Accès à l'expédition",
                    roleActuel,
                    "SUCCES"
            );

        } else {

            securityMessage.setText(
                    "Accès refusé : rôle AGENT requis."
            );

            ajouterJournal(
                    "Accès à l'expédition",
                    roleActuel,
                    "REFUSE"
            );
        }
    }

    private void ajouterJournal(
            String operation,
            String utilisateur,
            String resultat
    ) {

        String date = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        );

        journal.add(new JournalLigne(
                date,
                operation,
                utilisateur,
                resultat
        ));
    }

    public static class JournalLigne {

        private final SimpleStringProperty date;
        private final SimpleStringProperty operation;
        private final SimpleStringProperty utilisateur;
        private final SimpleStringProperty resultat;

        public JournalLigne(
                String date,
                String operation,
                String utilisateur,
                String resultat
        ) {
            this.date = new SimpleStringProperty(date);
            this.operation = new SimpleStringProperty(operation);
            this.utilisateur = new SimpleStringProperty(utilisateur);
            this.resultat = new SimpleStringProperty(resultat);
        }

        public SimpleStringProperty dateProperty() {
            return date;
        }

        public SimpleStringProperty operationProperty() {
            return operation;
        }

        public SimpleStringProperty utilisateurProperty() {
            return utilisateur;
        }

        public SimpleStringProperty resultatProperty() {
            return resultat;
        }
    }
}