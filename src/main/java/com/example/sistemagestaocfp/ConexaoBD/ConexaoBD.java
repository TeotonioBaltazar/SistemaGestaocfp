package com.example.sistemagestaocfp.ConexaoBD;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD{
    // Adicione &allowPublicKeyRetrieval=true no final da string
    private static final String URL = "jdbc:mysql://localhost:3306/SistemcontroleFP?useTimezone=true&serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String SENHA = "##942714230teo";


    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (ClassNotFoundException e) {
            System.out.println(" O driver do MySQL não foi encontrado!");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("Falha ao conectar à base de dados SGCFP!");
            e.printStackTrace();
            return null;
        }
    }
}