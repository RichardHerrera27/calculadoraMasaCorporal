package com.mycompany.calculadoraindicemc;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        Parent root = loadFXML("calculadora");
        Scene scene = new Scene(root, 780, 520);
        stage.setTitle("Calculadora de IMC");
        stage.setScene(scene);
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        String ruta = "/com/mycompany/calculadoraindicemc/fxml/" + fxml + ".fxml";
        URL location = App.class.getResource(ruta);
        if (location == null) {
            throw new IllegalStateException("No se encontró el archivo FXML en: " + ruta);
        }
        FXMLLoader fxmlLoader = new FXMLLoader(location);
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
