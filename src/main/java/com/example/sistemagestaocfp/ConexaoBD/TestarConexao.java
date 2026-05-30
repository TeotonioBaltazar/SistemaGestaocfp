package com.example.sistemagestaocfp.ConexaoBD;


import java.sql.Connection;

public class TestarConexao {
    public static void main(String[] args) {
        System.out.println("A ligar ao MySQL Workbench...");
        Connection conexao = ConexaoBD.conectar();

        if (conexao != null) {
            System.out.println("SUCESSO ABSOLUTO! O Java 21 ligou-se !");
            try { conexao.close(); } catch (Exception e) {}
        } else {
            System.out.println("❌ A conexão falhou. Verifica se o servidor huuuu");
        }
    }
}