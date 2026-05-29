package com.example.sistemagestaocfp;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//


import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RecuperarSenhaController {
    public RecuperarSenhaController() {
    }

    public void voltarLogin(ActionEvent event) throws Exception {
        Parent root = (Parent)FXMLLoader.load(this.getClass().getResource("/com/example/sistemagestaocfp/fmxl/Login.fxml"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}
