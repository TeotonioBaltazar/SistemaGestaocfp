package com.example.sistemagestaocfp;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class NovaCategoriaController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNome;
    @FXML private TextField txtValor;
    @FXML private TextArea txtDescricao;

    @FXML
    private void salvar() {
        // Captura dos dados
        String tipo = cbTipo.getValue();
        String nome = txtNome.getText();
        String valor = txtValor.getText();
        String descricao = txtDescricao.getText();

        // Validação básica
        if (tipo == null || nome.isEmpty() || valor.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.ERROR, "Por favor, preencha todos os campos obrigatórios.");
            alerta.showAndWait();
            return;
        }

        // Aqui vai a lógica para salvar na base de dados
        System.out.println("Salvando: " + tipo + " - " + nome + " - " + valor);

        // Fechar a janela
        fecharJanela();
    }

    @FXML
    private void cancelar() {
        fecharJanela();
    }

    private void fecharJanela() {
        Stage stage = (Stage) txtNome.getScene().getWindow();
        stage.close();
    }
}