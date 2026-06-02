package com.example.sistemagestaocfp.service;

import com.example.sistemagestaocfp.DAO.UsuarioDAO;
import com.example.sistemagestaocfp.model.Usuario;
import com.example.sistemagestaocfp.util.PasswordUtil;
import com.example.sistemagestaocfp.util.ValidacaoUtil;

public class AuthService {
    private UsuarioDAO usuarioDAO;

    public AuthService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    // MÉTODO DE CADASTRO
    public String cadastrar(String primeiroNome, String ultimoNome, String telefone,
                            String email, String senha, String confirmarSenha) {

        // Validar campos vazios
        if (ValidacaoUtil.camposVazios(primeiroNome, ultimoNome, telefone, email, senha, confirmarSenha)) {
            return "Todos os campos são obrigatórios!";
        }

        // Validar email
        if (!ValidacaoUtil.validarEmail(email)) {
            return "Email inválido!";
        }

        // Validar telefone
        if (!ValidacaoUtil.validarTelefone(telefone)) {
            return "Telefone inválido! (Deve ter 10 ou 11 dígitos)";
        }

        // Validar senha
        if (!ValidacaoUtil.validarSenha(senha)) {
            return "Senha deve ter no mínimo 6 caracteres!";
        }

        // Verificar se senhas conferem
        if (!senha.equals(confirmarSenha)) {
            return "As senhas não conferem!";
        }

        // Verificar se email já existe
        Usuario usuarioExistente = usuarioDAO.buscarPorEmail(email);
        if (usuarioExistente != null) {
            return "Email já cadastrado!";
        }

        // Criptografar senha
        String senhaHash = PasswordUtil.criptografar(senha);

        // Salvar no banco
        Usuario novoUsuario = new Usuario(primeiroNome, ultimoNome, telefone, email, senhaHash);
        boolean salvou = usuarioDAO.inserir(novoUsuario);

        if (salvou) {
            return "SUCCESS";
        } else {
            return "Erro ao cadastrar usuário!";
        }
    }

    // MÉTODO DE LOGIN
    public Usuario login(String email, String senha) {
        // Validar campos vazios
        if (ValidacaoUtil.camposVazios(email, senha)) {
            return null;
        }

        // Buscar usuário por email
        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        if (usuario == null) {
            return null; // Usuário não encontrado
        }

        // Verificar senha
        boolean senhaCorreta = PasswordUtil.verificar(senha, usuario.getSenhaHash());
        if (senhaCorreta) {
            return usuario; // Login bem sucedido
        }

        return null; // Senha incorreta
    }

    // MÉTODO DE RECUPERAR SENHA
    public String recuperarSenha(String email, String novaSenha, String confirmarSenha) {

        // Validar campos vazios
        if (ValidacaoUtil.camposVazios(email, novaSenha, confirmarSenha)) {
            return "Todos os campos são obrigatórios!";
        }

        // Validar email
        if (!ValidacaoUtil.validarEmail(email)) {
            return "Email inválido!";
        }

        // Validar nova senha
        if (!ValidacaoUtil.validarSenha(novaSenha)) {
            return "Senha deve ter no mínimo 6 caracteres!";
        }

        // Verificar se senhas conferem
        if (!novaSenha.equals(confirmarSenha)) {
            return "As senhas não conferem!";
        }

        // Verificar se email existe
        Usuario usuario = usuarioDAO.buscarPorEmail(email);
        if (usuario == null) {
            return "Email não encontrado!";
        }

        // Criptografar nova senha
        String novaSenhaHash = PasswordUtil.criptografar(novaSenha);

        // Atualizar senha no banco
        boolean atualizou = usuarioDAO.atualizarSenha(email, novaSenhaHash);

        if (atualizou) {
            return "SUCCESS";
        } else {
            return "Erro ao atualizar senha!";
        }
    }
}