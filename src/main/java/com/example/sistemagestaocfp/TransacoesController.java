package com.example.sistemagestaocfp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class TransacoesController {

    // Método utilitário centralizado para trocar de tela mantendo o ecrã inteiro no Ubuntu
    private void navegarPara(ActionEvent event, String fxmlFile, String titulo) {
        try {
            URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/" + fxmlFile);
            if (fxmlLocation == null) {
                fxmlLocation = getClass().getResource("fmxl/" + fxmlFile);
            }

            if (fxmlLocation == null) {
                throw new IOException("Ficheiro FXML '" + fxmlFile + "' não foi encontrado.");
            }

            FXMLLoader loader = new FXMLLoader(fxmlLocation);
            Parent root = loader.load();

            // Resgata o Stage (janela) atual através do evento do clique
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle(titulo);

            // Força o ecrã inteiro para evitar que a nova janela encolha
            stage.setMaximized(false);
            stage.setMaximized(true);
            stage.show();

        } catch (IOException e) {
            System.err.println("Erro ao mudar para a tela: " + fxmlFile);
            e.printStackTrace();
        }
    }

    @FXML
    void abrirDashboard(ActionEvent event) {
        GerenciadorJanelas.trocarTela(event, "Dashboard.fxml");
    }

    @FXML
    void abrirCategorias(ActionEvent event) {
        GerenciadorJanelas.trocarTela(event, "Categorias.fxml");
    }

}