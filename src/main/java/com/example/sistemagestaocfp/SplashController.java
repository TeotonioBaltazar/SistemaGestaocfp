package com.example.sistemagestaocfp;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SplashController implements Initializable {

    @FXML
    private ImageView logo; // Certifica-te de que este ID existe no splash-view.fxml

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // ✨ 1. Inicia o efeito "vai e vem" estilo Teams no ícone
        if (logo != null) {
            iniciarAnimacaoTeams(logo);
        }

        // 2. Thread temporizadora (Espera 4 segundos para mostrar os efeitos)
        new Thread(() -> {
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // Executa a transição suave de forma segura na UI Thread do JavaFX
            Platform.runLater(() -> iniciarTransicaoSuave());
        }).start();
    }

    private void iniciarAnimacaoTeams(ImageView icone) {
        TranslateTransition transicao = new TranslateTransition(Duration.millis(600), icone);
        transicao.setByY(-20);
        transicao.setAutoReverse(true);
        transicao.setCycleCount(Animation.INDEFINITE);
        transicao.play();
    }

    // ✨ 3. Novo método: Cria o efeito de esmaecer (Fade Out) antes de mudar de tela
    private void iniciarTransicaoSuave() {
        Stage stage = (Stage) Stage.getWindows().stream().filter(Window::isShowing).findFirst().orElse(null);

        if (stage != null && stage.getScene() != null) {
            Parent rootAtual = stage.getScene().getRoot();

            // Faz a tela atual desaparecer gradualmente em 800 milissegundos
            FadeTransition fadeOut = new FadeTransition(Duration.millis(800), rootAtual);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);

            // Assim que o efeito de desaparecer terminar, ele chama a tela de login
            fadeOut.setOnFinished(event -> fazerDesvioParaLogin(stage));
            fadeOut.play();
        } else {
            // Caso falhe por segurança, faz o desvio direto
            fazerDesvioParaLogin(stage);
        }
    }

    private void fazerDesvioParaLogin(Stage stage) {
        try {
            URL loginLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/Login.fxml");

            if (loginLocation == null) {
                System.err.println("[ERRO] O arquivo 'Login.fxml' não foi encontrado!");
                return;
            }

            FXMLLoader fxmlLoader = new FXMLLoader(loginLocation);
            Parent root = fxmlLoader.load();

            if (stage == null) {
                stage = (Stage) Stage.getWindows().stream().filter(Window::isShowing).findFirst().orElse(null);
            }

            if (stage != null) {
                // Configurações da nova tela maximizada
                stage.setTitle("SCFP");
                stage.setMaximized(true);
                stage.setScene(new Scene(root));
                stage.show();
            }

        } catch (IOException e) {
            System.err.println("[ERRO CRÍTICO] Falha ao ler o conteúdo do Login.fxml!");
            e.printStackTrace();
        }
    }
}