package ma.enset.examendesignpatterns.ui.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import org.springframework.stereotype.Component;

@Component
public class TarificationController {

    @FXML private TextField poidsField;
    @FXML private TextField distanceField;

    @FXML private ComboBox<String> politiqueCombo;

    @FXML private CheckBox suiviCheck;
    @FXML private CheckBox manutentionCheck;

    @FXML private Label resultatLabel;
    @FXML private Label detailsLabel;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {

        politiqueCombo.getItems().addAll(
                "Standard",
                "Express",
                "Ancien calculateur (Adapter)"
        );
    }

    @FXML
    public void calculerTarif() {

        try {
            double poids = Double.parseDouble(poidsField.getText());
            double distance = Double.parseDouble(distanceField.getText());

            String politique = politiqueCombo.getValue();

            if (poids <= 0 || distance <= 0 || politique == null) {
                messageLabel.setText(
                        "Veuillez compléter les informations."
                );
                return;
            }

            double options = 0;

            if (suiviCheck.isSelected()) {
                options += 3;
            }

            if (manutentionCheck.isSelected()) {
                options += 7;
            }

            /*
             * Le calcul métier sera délégué à PolitiqueTarifaire
             * et aux décorateurs dans la prochaine étape.
             */

            resultatLabel.setText("-- DH");

            detailsLabel.setText(
                    "Politique : " + politique
                            + " | Options : " + options + " DH"
            );

            messageLabel.setText(
                    "Paramètres validés. Calcul métier à connecter."
            );

        } catch (NumberFormatException e) {
            messageLabel.setText("Poids ou distance invalide.");
        }
    }

    @FXML
    public void reinitialiser() {

        poidsField.clear();
        distanceField.clear();

        politiqueCombo.setValue(null);

        suiviCheck.setSelected(false);
        manutentionCheck.setSelected(false);

        resultatLabel.setText("-- DH");
        detailsLabel.setText("");
        messageLabel.setText("");
    }
}