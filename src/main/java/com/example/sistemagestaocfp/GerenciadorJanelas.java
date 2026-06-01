package com.example.sistemagestaocfp;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class GerenciadorJanelas {

    public static void trocarTela(ActionEvent event, String nomeFxml) {
        try {
            // 1. Procura o arquivo de forma segura
            URL fxmlLocation = GerenciadorJanelas.class.getResource("/com/example/sistemagestaocfp/fmxl/" + nomeFxml);
            if (fxmlLocation == null) {
                fxmlLocation = GerenciadorJanelas.class.getResource("fmxl/" + nomeFxml);
            }

            if (fxmlLocation == null) {
                System.err.println("❌ FXML não encontrado: " + nomeFxml);
                return;
            }

            // 2. Carrega o FXML de forma ultra rápida
            Parent root = FXMLLoader.load(fxmlLocation);

            // 3. Pega o Stage atual pelo clique do botão
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // 4. Substitui o Root instantaneamente (Mantém ecrã inteiro fluido)
            stage.getScene().setRoot(root);

        } catch (IOException e) {
            System.err.println("❌ Erro ao carregar a tela: " + nomeFxml);
            e.printStackTrace();
        }
    }
}