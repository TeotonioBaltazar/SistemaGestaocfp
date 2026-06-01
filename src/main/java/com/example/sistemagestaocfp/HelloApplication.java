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
        // 1. Carrega o Splash Screen
        URL splashLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/splash-view.fxml");
        if (splashLocation == null) {
            splashLocation = getClass().getResource("fmxl/splash-view.fxml");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(splashLocation);
        Scene scene = new Scene(fxmlLoader.load());

        // Configuração inicial do Stage (Sem barras decorativas e Maximizado)
        stage.initStyle(StageStyle.UNDECORATED);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();

        // 2. Temporizador de 3 segundos usando o FadeTransition
        FadeTransition delay = new FadeTransition(Duration.seconds(3), scene.getRoot());
        delay.setFromValue(1.0);
        delay.setToValue(1.0);
        delay.play();

        // 3. QUANDO TERMINAR: Troca o conteúdo SEM fechar a janela
        delay.setOnFinished(event -> {
            try {
                // Procura o arquivo de Login
                URL loginLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/Login.fxml");
                if (loginLocation == null) {
                    loginLocation = getClass().getResource("fmxl/Login.fxml");
                }

                if (loginLocation == null) {
                    System.err.println("❌ Erro: Não encontrou o arquivo Login.fxml");
                    return;
                }

                // Carrega a nova Scene de Login
                FXMLLoader loginLoader = new FXMLLoader(loginLocation);
                Scene loginScene = new Scene(loginLoader.load());

                // 🔥 O SEGREDO AQUI: Reutiliza o mesmo 'stage' em vez de fazer close()
                stage.setScene(loginScene);

                // Garante que ele continua em ecrã inteiro no Ubuntu
                stage.setMaximized(true);

            } catch (IOException e) {
                System.err.println("Erro ao transitar para a tela de Login!");
                e.printStackTrace();
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}