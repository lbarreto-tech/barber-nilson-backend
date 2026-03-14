package com.barbershop.irmaonilson.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class AgendamentoDTO {

    private Long id;

    private ClienteDTO cliente;
    private BarbeiroDTO barbeiro;
    private ServicoDTO servico;

    private LocalDate data;
    private LocalTime horario;
    private BigDecimal valor;

    public AgendamentoDTO() {
    }

    public AgendamentoDTO(Long id, ClienteDTO cliente, BarbeiroDTO barbeiro, ServicoDTO servico,
                          LocalDate data, LocalTime horario, BigDecimal valor) {
        this.id = id;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.servico = servico;
        this.data = data;
        this.horario = horario;
        this.valor = valor;
    }

    public Long getId() {
        return id;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public BarbeiroDTO getBarbeiro() {
        return barbeiro;
    }

    public ServicoDTO getServico() {
        return servico;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public void setBarbeiro(BarbeiroDTO barbeiro) {
        this.barbeiro = barbeiro;
    }

    public void setServico(ServicoDTO servico) {
        this.servico = servico;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}
