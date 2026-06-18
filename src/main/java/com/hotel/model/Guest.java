package com.hotel.model;

public class Guest {
    // Atributos baseados na tabela do banco e no seu UML
    private int id;
    private String name;
    private String cpf;
    private String phone;
    private String email;

    // Construtor vazio (importante para o Java conseguir manipular o objeto depois)
    public Guest() {
    }

    // Construtor completo (usamos para quando puxamos os dados do banco)
    public Guest(int id, String name, String cpf, String phone, String email) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.phone = phone;
        this.email = email;
    }

    // Construtor sem ID (usamos na hora de cadastrar um novo hóspede, pois o banco gera o ID sozinho)
    public Guest(String name, String cpf, String phone, String email) {
        this.name = name;
        this.cpf = cpf;
        this.phone = phone;
        this.email = email;
    }

    // Métodos Getters e Setters (para podermos ler e alterar os dados de forma segura)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}