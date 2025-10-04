package org.example.model;

import java.time.LocalDateTime;

public class Mensalista {
    private Long id;
    private String matricula;
    private String nome;
    private String cargo;
    private Double salario;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Mensalista() {}

    public Mensalista(Long id, String matricula, String nome, String cargo, Double salario, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public Double getSalario() { return salario; }
    public void setSalario(Double salario) { this.salario = salario; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}

