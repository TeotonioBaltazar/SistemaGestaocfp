package com.example.sistemagestaocfp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;

public class CategoriasController {

    @FXML private Button btnDashboard;
    @FXML private Button btnTransacoes;
    @FXML private Button btnCategorias;

    private void trocarTela(ActionEvent event, String fxmlFile, String titulo) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(fxmlFile));
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(titulo);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println("Erro ao carregar a tela: " + fxmlFile);
            e.printStackTrace();
        }
    }

    @FXML
    void irParaDashboard(ActionEvent event) {
        trocarTela(event, "Dashboard.fxml", "SGCFP — Dashboard");
    }

    @FXML
    void irParaTransacoes(ActionEvent event) {
        trocarTela(event, "transacoes.fxml", "SGCFP — Transações");
    }

    @FXML
    void irParaCategorias(ActionEvent event) {
        // Já estamos aqui
    }

    @FXML
    public void initialize() {
        System.out.println("Tela de Categorias inicializada!");
    }
}