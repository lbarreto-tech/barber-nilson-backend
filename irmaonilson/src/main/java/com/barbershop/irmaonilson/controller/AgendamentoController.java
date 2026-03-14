package com.barbershop.irmaonilson.controller;


import com.barbershop.irmaonilson.dto.AgendamentoDTO;
import com.barbershop.irmaonilson.dto.AgendamentoRequestDTO;
import com.barbershop.irmaonilson.entity.Agendamento;
import com.barbershop.irmaonilson.service.AgendamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @PostMapping
    public Agendamento criar(@RequestBody AgendamentoRequestDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<Agendamento> listar() {
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void cancelar(@PathVariable Long id) {
        service.cancelar(id);
    }
}
