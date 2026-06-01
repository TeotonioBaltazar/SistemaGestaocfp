package com.example.sistemagestaocfp;

import javafx.animation.Animation;
import javafx.animation.Interpolator;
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
    private ImageView logo; // ID associado ao teu splash-view.fxml

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // 1. Inicia o efeito de flutuação contínuo idêntico ao Teams
        if (logo != null) {
            iniciarAnimacaoEstiloTeams(logo);
        }

        // 2. Conta exatamente 4 segundos em background mantendo a animação ativa
        new Thread(() -> {
            try {
                Thread.sleep(4000); // 4000ms = 4 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            // 3. Faz o desvio instantâneo e limpo para a tela de login
            Platform.runLater(() -> fazerDesvioParaLogin());
        }).start();
    }

    private void iniciarAnimacaoEstiloTeams(ImageView icone) {
        // Altera para 500ms para o movimento de vai e vem ser mais dinâmico
        TranslateTransition transicao = new TranslateTransition(Duration.millis(500), icone);
        transicao.setByY(-25); // Altura ideal de subida
        transicao.setAutoReverse(true); // Faz o efeito de volta (descer)
        transicao.setCycleCount(Animation.INDEFINITE); // Infinito até fechar a tela

        // 🔥 O SEGREDO DO TEAMS: Suaviza a subida e a descida no topo e na base
        transicao.setInterpolator(Interpolator.EASE_BOTH);

        transicao.play();
    }

    private void fazerDesvioParaLogin() {
        try {
            // Procura o arquivo FXML de Login
            URL loginLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/Login.fxml");
            if (loginLocation == null) {
                loginLocation = getClass().getResource("fmxl/Login.fxml");
            }

            if (loginLocation == null) {
                System.err.println("[ERRO] O arquivo 'Login.fxml' não foi encontrado!");
                return;
            }

            // Carrega a estrutura de Login de forma imediata na memória
            FXMLLoader fxmlLoader = new FXMLLoader(loginLocation);
            Parent root = fxmlLoader.load();

            // Resgata o Stage (janela) atual que está aberto
            Stage stage = (Stage) Stage.getWindows().stream()
                    .filter(Window::isShowing)
                    .findFirst()
                    .orElse(null);

            if (stage != null) {
                // Troca direta do conteúdo da Scene (Evita recriar a janela e piscar o ecrã)
                Scene novaCena = new Scene(root);
                stage.setScene(novaCena);
                stage.setTitle("SGCFP — Autenticação");
                stage.setMaximized(true); // Mantém em ecrã inteiro nativo do Ubuntu
            }

        } catch (IOException e) {
            System.err.println("[ERRO CRÍTICO] Falha ao transitar para o Login!");
            e.printStackTrace();
        }
    }
}