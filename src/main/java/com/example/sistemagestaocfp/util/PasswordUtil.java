package com.example.sistemagestaocfp.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String criptografar(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt());
    }

    public static boolean verificar(String senha, String hash) {
        return BCrypt.checkpw(senha, hash);
    }
}