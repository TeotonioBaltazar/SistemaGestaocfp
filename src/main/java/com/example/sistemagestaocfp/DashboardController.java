package com.example.sistemagestaocfp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DashboardController {

    @FXML private Button btnDashboard;
    @FXML private Button btnTransacoes;
    @FXML private Button btnCategorias;
    @FXML private Button btnNovaTransacao;

    @FXML
    public void irParaDashboard(ActionEvent event) {
        // Já estamos no Dashboard, não faz nada para evitar recargas desnecessárias
    }

    @FXML
    public void irParaTransacoes(ActionEvent event) {
        // Usa o GerenciadorJanelas para uma transição instantânea e fluida
        GerenciadorJanelas.trocarTela(event, "transacoes.fxml");
    }

    @FXML
    public void irParaCategorias(ActionEvent event) {
        // Transição limpa para a tela de Categorias
        GerenciadorJanelas.trocarTela(event, "Categorias.fxml");
    }

    @FXML
    public void abrirNovaTransacao(ActionEvent event) {
        // Vinculado ao botão azul ou verde de atalho para registrar movimentos
        GerenciadorJanelas.trocarTela(event, "transacoes.fxml");
    }


    @FXML
    public void initialize() {
        System.out.println("Dashboard inicializado com sucesso de forma ultra rápida!");
    }
}