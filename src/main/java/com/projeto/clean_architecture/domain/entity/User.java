package com.projeto.clean_architecture.domain.entity;
public class User {
    private Long id;
    private String username;
    private String email;

    public User(Long id, String username, String email) {
        // Aqui poderiam entrar validações de negócio.
        // Ex: if (username == null || username.isBlank()) throw new IllegalArgumentException("Username is required");
        this.id = id;
        this.username = username;
        this.email = email;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}