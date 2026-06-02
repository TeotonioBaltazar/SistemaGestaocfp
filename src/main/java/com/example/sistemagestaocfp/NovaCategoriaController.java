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
        try {
            // 1. Captura e Validação
            String tipo = cbTipo.getValue();
            String nome = txtNome.getText();
            String valor = txtValor.getText();
            String descricao = txtDescricao.getText();

            if (tipo == null || nome.isEmpty() || valor.isEmpty()) {
                Alert alerta = new Alert(Alert.AlertType.ERROR, "Por favor, preencha todos os campos obrigatórios.");
                alerta.showAndWait();
                return; // Interrompe o método se houver erro
            }

            // 2. Lógica para salvar na base de dados
            System.out.println("Salvando: " + tipo + " - " + nome + " - " + valor);

            // 3. Fechar a janela e voltar para a anterior
            fecharJanela();

        } catch (Exception e) {
            System.err.println("Erro ao salvar: " + e.getMessage());
            Alert alerta = new Alert(Alert.AlertType.ERROR, "Ocorreu um erro ao tentar salvar.");
            alerta.showAndWait();
        }
    }

    @FXML
    private void cancelar() {
        // Apenas fecha a janela sem salvar nada
        fecharJanela();
    }

    private void fecharJanela() {
        // Isso remove a janela atual da tela, revelando a anterior que estava atrás
        Stage stage = (Stage) txtNome.getScene().getWindow();
        stage.close();
    }
}