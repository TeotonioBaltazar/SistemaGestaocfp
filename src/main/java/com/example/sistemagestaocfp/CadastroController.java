package com.example.sistemagestaocfp;

import com.example.sistemagestaocfp.service.AuthService;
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

public class CadastroController {

    @FXML private TextField campoPrimeiroNome;
    @FXML private TextField campoUltimoNome;
    @FXML private TextField campoTelefone;
    @FXML private TextField campoEmail;
    @FXML private PasswordField campoSenha;
    @FXML private PasswordField campoConfirmarSenha;
    @FXML private Button botaoCadastrar;
    @FXML private Label labelMensagem;

    private AuthService authService;

    public CadastroController() {
        authService = new AuthService();
    }

    @FXML
    public void initialize() {
        botaoCadastrar.setOnAction(event -> cadastrar());
    }

    @FXML
    private void cadastrar() {
        String primeiroNome = campoPrimeiroNome.getText().trim();
        String ultimoNome = campoUltimoNome.getText().trim();
        String telefone = campoTelefone.getText().trim();
        String email = campoEmail.getText().trim();
        String senha = campoSenha.getText();
        String confirmarSenha = campoConfirmarSenha.getText();

        String resultado = authService.cadastrar(primeiroNome, ultimoNome, telefone, email, senha, confirmarSenha);

        if (resultado.equals("SUCCESS")) {
            labelMensagem.setStyle("-fx-text-fill: green;");
            labelMensagem.setText("✅ Cadastro realizado com sucesso!");
            limparCampos();
            mostrarAlerta("Sucesso", "Usuário cadastrado com sucesso!", Alert.AlertType.INFORMATION);
        } else {
            labelMensagem.setStyle("-fx-text-fill: red;");
            labelMensagem.setText("❌ " + resultado);
        }
    }

    private void limparCampos() {
        campoPrimeiroNome.clear();
        campoUltimoNome.clear();
        campoTelefone.clear();
        campoEmail.clear();
        campoSenha.clear();
        campoConfirmarSenha.clear();
    }

    private void mostrarAlerta(String titulo, String mensagem, Alert.AlertType tipo) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    // VOLTAR PARA LOGIN
    public void voltarLogin(ActionEvent event) {
        try {
            URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fmxl/Login.fxml");

            if (fxmlLocation == null) {
                throw new IOException("Arquivo Login.fxml não encontrado!");
            }

            FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
            Parent root = fxmlLoader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("SGCFP - Login");
            stage.setMaximized(false);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) {
            System.err.println("Erro ao voltar para o login: " + e.getMessage());
            e.printStackTrace();
        }
    }
}