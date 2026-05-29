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

public class LoginController {

    public LoginController() {
    }

    @FXML
    public void abrirCadastro(ActionEvent event) throws Exception {
        // Caminho corrigido para a estrutura do Maven no teu projeto
        URL cadastroLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/Cadastro.fxml");

        if (cadastroLocation == null) {
            throw new IOException("Não foi possível encontrar o ficheiro 'Cadastro.fxml' na pasta do projeto.");
        }

        Parent root = FXMLLoader.load(cadastroLocation);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void abrirRecuperacao(ActionEvent event) throws Exception {
        // Caminho corrigido para a estrutura do Maven no teu projeto
        URL recuperacaoLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/RecuperarSenha.fxml");

        if (recuperacaoLocation == null) {
            throw new IOException("Não foi possível encontrar o ficheiro 'RecuperarSenha.fxml' na pasta do projeto.");
        }

        Parent root = FXMLLoader.load(recuperacaoLocation);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}