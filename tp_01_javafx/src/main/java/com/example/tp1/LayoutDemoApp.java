package com.example.tp1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutDemoApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        Label header = new Label("Demo Layouts JavaFX");

        TextField inputField = new TextField();
        inputField.setPromptText("Entrez une tache");

        Button addButton = new Button("Ajouter");

        // HBox : aligne les composants horizontalement avec 10 px d'espacement
        HBox formRow = new HBox(10);
        formRow.setAlignment(Pos.CENTER);
        formRow.getChildren().addAll(inputField, addButton);

        // TextArea en lecture seule : zone d'affichage d'historique
        TextArea historyArea = new TextArea();
        historyArea.setEditable(false);
        historyArea.setPromptText("Les elements ajoutes apparaitront ici...");

        // VBox : empile verticalement la ligne de saisie et la zone d'historique
        VBox centerBox = new VBox(12);
        centerBox.setPadding(new Insets(20));
        centerBox.getChildren().addAll(formRow, historyArea);

        // BorderPane : layout structure (haut / centre / bas / gauche / droite)
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        BorderPane.setAlignment(header, Pos.CENTER); // aligne le header dans la zone haut
        root.setTop(header);       // zone haut
        root.setCenter(centerBox); // zone centrale prend tout l'espace restant

        addButton.setOnAction(event -> {
            String value = inputField.getText().trim();
            if (!value.isEmpty()) {
                // appendText ajoute a la suite sans effacer le contenu existant
                historyArea.appendText("- " + value + System.lineSeparator());
                inputField.clear(); // remet le champ a zero apres la saisie
            }
        });

        Scene scene = new Scene(root, 700, 420);

        primaryStage.setTitle("TP 01 - Layout Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
