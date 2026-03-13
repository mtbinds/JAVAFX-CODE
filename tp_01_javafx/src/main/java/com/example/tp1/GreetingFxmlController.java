package com.example.tp1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class GreetingFxmlController {

    @FXML
    private TextField nameField;

    @FXML
    private Label resultLabel;

    @FXML
    private void handleGreet() {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            resultLabel.setText("Veuillez saisir un prenom.");
        } else {
            resultLabel.setText("Bonjour " + name + ", bienvenue depuis FXML.");
        }
    }
}
