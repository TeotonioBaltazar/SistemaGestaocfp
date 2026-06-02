package com.example.sistemagestaocfp.model;

import java.time.LocalDateTime;

public class Usuario {
    private int id;
    private String primeiroNome;    // mudou
    private String ultimoNome;      // mudou
    private String telefone;
    private String email;
    private String senhaHash;
    private LocalDateTime createdAt;

    // Construtores
    public Usuario() {}

    public Usuario(String primeiroNome, String ultimoNome, String telefone, String email, String senhaHash) {
        this.primeiroNome = primeiroNome;
        this.ultimoNome = ultimoNome;
        this.telefone = telefone;
        this.email = email;
        this.senhaHash = senhaHash;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPrimeiroNome() { return primeiroNome; }
    public void setPrimeiroNome(String primeiroNome) { this.primeiroNome = primeiroNome; }

    public String getUltimoNome() { return ultimoNome; }
    public void setUltimoNome(String ultimoNome) { this.ultimoNome = ultimoNome; }

    // Método para pegar nome completo (quando precisar)
    public String getNomeCompleto() {
        return primeiroNome + " " + ultimoNome;
    }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}