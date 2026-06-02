package com.example.sistemagestaocfp.util;

public class ValidacaoUtil {

    public static boolean validarEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(regex);
    }

    public static boolean validarTelefone(String telefone) {
        if (telefone == null || telefone.isEmpty()) return false;
        String apenasNumeros = telefone.replaceAll("[^0-9]", "");
        return apenasNumeros.length() >= 9 && apenasNumeros.length() <= 11;
    }

    public static boolean validarSenha(String senha) {
        return senha != null && senha.length() >= 6;
    }

    public static boolean camposVazios(String... campos) {
        for (String campo : campos) {
            if (campo == null || campo.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }
}