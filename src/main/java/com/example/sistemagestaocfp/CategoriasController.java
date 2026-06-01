package com.example.sistemagestaocfp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class CategoriasController {

    @FXML private Button btnDashboard;
    @FXML private Button btnTransacoes;
    @FXML private Button btnCategorias;

    @FXML
    public void irParaDashboard(ActionEvent event) {
        // Usa o gerenciador central para uma transição instantânea
        GerenciadorJanelas.trocarTela(event, "Dashboard.fxml");
    }

    @FXML
    public void irParaTransacoes(ActionEvent event) {
        // Transição direta e ultra rápida para as Transações
        GerenciadorJanelas.trocarTela(event, "transacoes.fxml");
    }

    @FXML
    public void irParaCategorias(ActionEvent event) {
        // Já estamos na tela de Categorias, não faz nada para evitar recargas desnecessárias
    }

    @FXML
    public void initialize() {
        System.out.println("CategoriasController carregado com sucesso de forma ultra rápida!");
    }
}