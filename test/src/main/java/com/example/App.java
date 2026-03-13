package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Labeled;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {

        scene = new Scene(loadFXML("primary"), 640, 480);

        BorderPane root = new BorderPane();
        HBox toolbar = new HBox();
        Button button1 = new Button("Button 1");
        Button button2 = new Button("Button 2");
        toolbar.getChildren().addAll(button1, button2);

        Button contentPane = new Button("Content Area");
        Button statusLabel = new Button("Status Bar");
        Text titleField = new Text("le titre de la page");

        root.setTop(toolbar);
        root.setCenter(contentPane);
        root.setBottom(statusLabel);

        Scene scene2 = new Scene(root, 640, 480);

        // Load the CSS file and apply it to the scene
        scene2.getStylesheets().add(getClass().getResource("/styles/app.css").toExternalForm());

        contentPane.getStyleClass().add("label-title");
        statusLabel.getStyleClass().add("primary-button");

        // Ajout d'une action lorsque le bouton est clique
        contentPane.setOnAction(event -> {
            String title = titleField.getText();
            statusLabel.setText("Ajout demandé pour : " + title);
        });

        // Boite de dialogue

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Confirmation");
        alert.setHeaderText("Suppression");
        alert.setContentText("Voulez-vous vraiment supprimer cette tâche ?");
        alert.showAndWait();

        contentPane.disableProperty().bind(titleField.textProperty().isEmpty());

        stage.setScene(scene2);

        // stage.setScene(scene);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}