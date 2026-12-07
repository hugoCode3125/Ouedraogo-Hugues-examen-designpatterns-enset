package ma.enset.examendesignpatterns.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;

import org.springframework.stereotype.Component;

@Component
public class DashboardController {

    @FXML private Label totalExpeditions;
    @FXML private Label enTransit;
    @FXML private Label livrees;

    @FXML private TableView<?> tableExpeditions;

    @FXML private TableColumn<?, ?> colReference;
    @FXML private TableColumn<?, ?> colDepart;
    @FXML private TableColumn<?, ?> colArrivee;
    @FXML private TableColumn<?, ?> colEtat;

    @FXML
    public void initialize() {
        // Les données seront connectées aux services métier ensuite.
        totalExpeditions.setText("0");
        enTransit.setText("0");
        livrees.setText("0");
    }
}