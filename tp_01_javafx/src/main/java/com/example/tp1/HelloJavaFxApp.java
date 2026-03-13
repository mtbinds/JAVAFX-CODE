package com.example.tp1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloJavaFxApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Cree un libelle texte qui sera affiche au centre de la fenetre
        Label message = new Label("Bienvenue dans votre premiere application JavaFX");

        // StackPane : layout minimal qui centre son contenu
        StackPane root = new StackPane();
        root.getChildren().add(message); // ajoute le label au graphe de scene

        // La Scene definit le contenu visible et les dimensions de la fenetre
        Scene scene = new Scene(root, 640, 360);

        // Stage = la fenetre systeme ; on lui attache la Scene puis on l'affiche
        primaryStage.setTitle("TP 01 - Hello JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Demarre le runtime JavaFX depuis le thread principal
        launch(args);
    }
}
