package com.example.sistemagestaocfp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/splash-view.fxml");

        if (fxmlLocation == null) {
            fxmlLocation = getClass().getResource("fmxl/splash-view.fxml");
        }

        if (fxmlLocation == null) {
            throw new IOException("Não foi possível encontrar o ficheiro 'splash-view.fxml'.");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
        Scene scene = new Scene(fxmlLoader.load());

        // 1. Remove a barra superior do sistema (fecha, maximiza, minimiza)
        stage.initStyle(StageStyle.UNDECORATED);

        stage.setScene(scene);

        // ✨ 2. Força a tela de Splash a abrir e ocupar todo o ecrã do computador
        stage.setMaximized(true);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}