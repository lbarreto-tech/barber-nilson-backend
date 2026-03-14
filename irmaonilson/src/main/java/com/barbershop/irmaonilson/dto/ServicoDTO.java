package com.barbershop.irmaonilson.dto;

import java.math.BigDecimal;

public class ServicoDTO {

    private Long id;
    private String nome;
    private BigDecimal preco;
    private Boolean ativo;

    public ServicoDTO() {
    }

    public ServicoDTO(Long id, String nome, BigDecimal preco, Boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
