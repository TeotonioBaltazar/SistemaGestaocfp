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

    // Método centralizado para trocar de tela e FORÇAR ecrã inteiro em todas
    private void mudarTela(ActionEvent event, String fxmlFile, String titulo) {
        try {
            // Encontra o arquivo FXML dentro da pasta /fmxl/
            URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/" + fxmlFile);

            if (fxmlLocation == null) {
                fxmlLocation = getClass().getResource("fmxl/" + fxmlFile);
            }

            if (fxmlLocation == null) {
                throw new IOException("Não foi possível encontrar o ficheiro '" + fxmlFile + "' na pasta /fmxl/.");
            }

            // Carrega o FXML de forma instanciada (Evita o erro de Location is Required)
            FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
            Parent root = fxmlLoader.load();

            // Pega a janela atual
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Aplica a nova cena
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);

            // 🔥 TRUQUE DE OURO: Desativa o modo maximizado e ativa-o novamente.
            // Isto força o Windows/Ubuntu a redesenhar a janela em ecrã inteiro,
            // mesmo que o FXML anterior ou atual tenha tamanhos diferentes.
            stage.setMaximized(false);
            stage.setMaximized(true);

            stage.show();

        } catch (IOException e) {
            System.err.println("Erro ao carregar a tela: " + fxmlFile);
            e.printStackTrace();
        }
    }

    @FXML
    public void realizarLogin(ActionEvent event) throws Exception {
        // Ao entrar, vai para o Dashboard em ecrã inteiro
        mudarTela(event, "Dashboard.fxml", "SGCFP — Dashboard Principal");
    }

    @FXML
    public void abrirCadastro(ActionEvent event) throws Exception {
        // Vai para a tela de Cadastro ocupando também o ecrã inteiro
        mudarTela(event, "Cadastro.fxml", "SGCFP — Criar Conta");
    }

    @FXML
    public void abrirRecuperacao(ActionEvent event) throws Exception {
        // Vai para a tela de Recuperar Senha ocupando também o ecrã inteiro
        mudarTela(event, "RecuperarSenha.fxml", "SGCFP — Recuperar Senha");
    }
}