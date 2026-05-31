package com.example.sistemagestaocfp;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;
import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // 1. Caminho CORRETO do Splash Screen (dentro da pasta /fmxl/)
        URL splashLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/splash-view.fxml");
        if (splashLocation == null) {
            splashLocation = getClass().getResource("fmxl/splash-view.fxml");
        }
        if (splashLocation == null) {
            throw new IOException("Não foi possível encontrar o ficheiro 'splash-view.fxml' no caminho especificado.");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(splashLocation);
        Scene scene = new Scene(fxmlLoader.load());

        // Configurações do Splash (Sem bordas e Maximizado)
        stage.initStyle(StageStyle.UNDECORATED);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        // 2. Temporizador de 3 segundos para a Splash Screen
        FadeTransition delay = new FadeTransition(Duration.seconds(3), scene.getRoot());
        delay.setFromValue(1.0);
        delay.setToValue(1.0);
        delay.play();

        // 3. Quando terminarem os 3 segundos, fecha o Splash e abre o Dashboard
        delay.setOnFinished(event -> {
            try {
                // Fechar a janela do Splash
                stage.close();

                // CORREÇÃO DO CAMINHO: O Dashboard também está dentro de /fmxl/ na tua árvore de projeto!
                URL dashboardLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/Dashboard.fxml");
                if (dashboardLocation == null) {
                    dashboardLocation = getClass().getResource("fmxl/Dashboard.fxml");
                }

                if (dashboardLocation == null) {
                    System.err.println("ERRO CRÍTICO: Não foi possível encontrar o ficheiro 'Dashboard.fxml' em /fmxl/!");
                    return;
                }

                // Carregar e exibir o Dashboard Principal
                FXMLLoader dashLoader = new FXMLLoader(dashboardLocation);
                Scene dashScene = new Scene(dashLoader.load());

                Stage dashStage = new Stage();
                dashStage.setTitle("SGCFP — Sistema de Gestão Financeira Pessoal");
                dashStage.setScene(dashScene);
                dashStage.setMaximized(true); // Abre em ecrã inteiro igual ao demo
                dashStage.show();

            } catch (IOException e) {
                System.err.println("Erro ao carregar o Dashboard após a Splash Screen!");
                e.printStackTrace();
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}