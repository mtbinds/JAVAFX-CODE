package com.example.tp1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DialogsDemoApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        TextField field = new TextField();
        field.setPromptText("Entrez une valeur");

        Button confirmButton = new Button("Confirmer");
        Label statusLabel = new Label("Aucune action effectuee");

        confirmButton.setOnAction(event -> {
            String value = field.getText().trim();

            if (value.isEmpty()) {
                // AlertType.ERROR : boite de dialogue d'erreur (icone rouge)
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur de saisie");
                alert.setHeaderText("Champ vide");
                alert.setContentText("Vous devez saisir une valeur avant de confirmer.");
                // showAndWait() bloque l'execution jusqu'a la fermeture de la boite
                alert.showAndWait();

                statusLabel.setText("Erreur : champ vide");
            } else {
                // AlertType.INFORMATION : confirmation informative (icone bleue)
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Confirmation");
                alert.setHeaderText("Saisie validee");
                alert.setContentText("Vous avez saisi : " + value);
                alert.showAndWait();

                statusLabel.setText("Derniere valeur validee : " + value);
            }
        });

        VBox root = new VBox(12);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(new Label("Demo Alert JavaFX"), field, confirmButton, statusLabel);

        Scene scene = new Scene(root, 540, 320);

        primaryStage.setTitle("TP 01 - Dialogs Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
