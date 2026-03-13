package com.example.tp1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GreetingApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label title = new Label("Mini ecran d'accueil");
        // Champ texte : setPromptText affiche un texte grise quand le champ est vide
        TextField nameField = new TextField();
        nameField.setPromptText("Entrez votre prenom");

        Button greetButton = new Button("Dire bonjour");
        Label resultLabel = new Label(""); // resultat mis a jour dynamiquement

        // Gestionnaire d'evenement : declenche au clic sur le bouton
        greetButton.setOnAction(event -> {
            // trim() supprime les espaces en debut/fin de chaine
            String name = nameField.getText().trim();

            // Validation simple : champ obligatoire
            if (name.isEmpty()) {
                resultLabel.setText("Veuillez saisir un prenom.");
            } else {
                // Mise a jour reactive du libelle sans recreer la vue
                resultLabel.setText("Bonjour " + name + ", bienvenue dans JavaFX.");
            }
        });

        // VBox : empile verticalement les composants avec un espacement de 12 px
        VBox root = new VBox(12);
        root.setPadding(new Insets(20)); // marges internes
        root.setAlignment(Pos.CENTER);   // centrage horizontal
        root.getChildren().addAll(title, nameField, greetButton, resultLabel);

        Scene scene = new Scene(root, 500, 320);

        primaryStage.setTitle("TP 01 - Greeting App");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
