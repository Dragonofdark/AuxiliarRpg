package com.mycompany.auxiliarrpg;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        try {

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/mycompany/auxiliarrpg/fxml/dashboard.fxml"));
            Parent root = fxmlLoader.load();
            Scene scene = new Scene(root, 800, 600);
            String css = getClass().getResource("/com/mycompany/auxiliarrpg/fxml/css/style.css").toExternalForm();
            scene.getStylesheets().add(css);
            stage.setTitle("Gerenciador de RPG - Auxiliar do Mestre");
            stage.setScene(scene);
            stage.centerOnScreen();

            stage.show();

        } catch (IOException e) {
            System.err.println("Erro crítico ao iniciar o aplicativo:");
            System.err.println("Verifique se o arquivo dashboard.fxml está em src/main/resources/com.mycompany.auxilarrpg.fxml");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}