package com.barbershop.irmaonilson.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "barbeiros")
public class Barbeiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true, nullable = false)
    private String email;

    private String senha;

    private String telefone;

    @ManyToOne
    @JoinColumn(name = "criado_por")
    private Barbeiro criadoPor;

    @Enumerated(EnumType.STRING)
    private Role role = Role.BARBEIRO;

    public Barbeiro() {
    }

    public Barbeiro(Long id, String nome, String email, String senha, String telefone, Barbeiro criadoPor, Role role) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.telefone = telefone;
        this.criadoPor = criadoPor;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public String getTelefone() {
        return telefone;
    }

    public Barbeiro getCriadoPor() {
        return criadoPor;
    }

    public Role getRole() {
        return role;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setCriadoPor(Barbeiro criadoPor) {
        this.criadoPor = criadoPor;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
