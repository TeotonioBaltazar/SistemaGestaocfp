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

public class RecuperarSenhaController {

    @FXML private TextField txtEmailRecuperacao;
    @FXML private PasswordField txtNovaSenha;
    @FXML private PasswordField txtConfirmarNovaSenha;
    @FXML private Button btnRecuperar;
    @FXML private Label labelMensagem;

    private AuthService authService;

    @FXML
    public void initialize() {
        authService = new AuthService();
        btnRecuperar.setOnAction(event -> recuperarSenha());
    }

    public void recuperarSenha() {
        String email = txtEmailRecuperacao.getText().trim();
        String novaSenha = txtNovaSenha.getText();
        String confirmarSenha = txtConfirmarNovaSenha.getText();

        String resultado = authService.recuperarSenha(email, novaSenha, confirmarSenha);

        if (resultado.equals("SUCCESS")) {
            labelMensagem.setStyle("-fx-text-fill: green;");
            labelMensagem.setText("✅ Senha alterada com sucesso!");
            limparCampos();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Sucesso");
            alert.setHeaderText(null);
            alert.setContentText("Senha alterada! Faça login com sua nova senha.");
            alert.showAndWait();

            voltarParaLogin();
        } else {
            labelMensagem.setStyle("-fx-text-fill: red;");
            labelMensagem.setText("❌ " + resultado);
        }
    }

    private void limparCampos() {
        txtEmailRecuperacao.clear();
        txtNovaSenha.clear();
        txtConfirmarNovaSenha.clear();
    }

    private void voltarParaLogin() {
        try {
            URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fxml/Login.fxml");
            FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
            Parent root = fxmlLoader.load();
            Stage stage = (Stage) btnRecuperar.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("SGCFP - Login");
            stage.setMaximized(false);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void voltarLogin(ActionEvent event) {
        try {
            URL fxmlLocation = getClass().getResource("/com/example/sistemagestaocfp/fxml/Login.fxml");
            FXMLLoader fxmlLoader = new FXMLLoader(fxmlLocation);
            Parent root = fxmlLoader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("SGCFP - Login");
            stage.setMaximized(false);
            stage.setMaximized(true);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}