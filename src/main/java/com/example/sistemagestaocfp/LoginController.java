package com.example.sistemagestaocfp;

import com.example.sistemagestaocfp.service.AuthService;
import com.example.sistemagestaocfp.model.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class LoginController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private Label labelMensagem;
    @FXML private Button btnEntrar;
    @FXML private Hyperlink linkRecuperar;
    @FXML private Button btnCriarConta;

    private AuthService authService;

    public LoginController() {
        this.authService = new AuthService();
    }

    // Método para trocar de tela
    private void mudarTela(ActionEvent event, String fxmlFile, String titulo) {
        try {
            URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/" + fxmlFile);

            if (fxmlLocation == null) {
                throw new IOException("Arquivo '" + fxmlFile + "' não encontrado na pasta /fmxl/");
            }

            FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);
            stage.setMaximized(false);
            stage.setMaximized(true);
            stage.show();

        } catch (IOException e) {
            System.err.println("Erro ao carregar a tela: " + fxmlFile);
            e.printStackTrace();
        }
    }

    // REALIZAR LOGIN
    @FXML
    public void realizarLogin(ActionEvent event) {
        String email = txtEmail.getText().trim();
        String senha = txtSenha.getText();

        if (email.isEmpty() || senha.isEmpty()) {
            labelMensagem.setStyle("-fx-text-fill: red;");
            labelMensagem.setText("❌ Preencha email e senha!");
            return;
        }

        Usuario usuario = authService.login(email, senha);

        if (usuario != null) {
            labelMensagem.setStyle("-fx-text-fill: green;");
            labelMensagem.setText("✅ Login realizado! Bem-vindo, " + usuario.getPrimeiroNome());
            mudarTela(event, "Dashboard.fxml", "SGCFP - Dashboard Principal");
        } else {
            labelMensagem.setStyle("-fx-text-fill: red;");
            labelMensagem.setText("❌ Email ou senha incorretos!");
            txtSenha.clear();
        }
    }

    // ABRIR CADASTRO
    @FXML
    public void abrirCadastro(ActionEvent event) {
        mudarTela(event, "Cadastro.fxml", "SGCFP - Criar Conta");
    }

    // ABRIR RECUPERAR SENHA
    @FXML
    public void abrirRecuperacao(ActionEvent event) {
        mudarTela(event, "RecuperarSenha.fxml", "SGCFP - Recuperar Senha");
    }
}