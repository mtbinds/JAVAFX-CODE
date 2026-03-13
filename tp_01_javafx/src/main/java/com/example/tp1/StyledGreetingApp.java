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

public class StyledGreetingApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label title = new Label("Accueil JavaFX style");
        // Attache une classe CSS au node pour le styliser depuis app.css
        title.getStyleClass().add("app-title");

        TextField nameField = new TextField();
        nameField.setPromptText("Saisissez votre prenom");
        nameField.getStyleClass().add("name-field"); // selecteur CSS : .name-field

        Button greetButton = new Button("Valider");
        greetButton.getStyleClass().add("primary-button"); // selecteur CSS : .primary-button

        Label resultLabel = new Label("");
        resultLabel.getStyleClass().add("result-label");

        greetButton.setOnAction(event -> {
            String value = nameField.getText().trim();
            if (value.isEmpty()) {
                resultLabel.setText("Champ vide : merci de saisir votre prenom.");
            } else {
                resultLabel.setText("Bonjour " + value + " !");
            }
        });

        VBox root = new VBox(14);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("root-container");
        root.getChildren().addAll(title, nameField, greetButton, resultLabel);

        Scene scene = new Scene(root, 560, 360);
        scene.getStylesheets().add(
            getClass().getResource("/com/example/tp1/app.css").toExternalForm()
        );

        primaryStage.setTitle("TP 01 - Styled Greeting");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
