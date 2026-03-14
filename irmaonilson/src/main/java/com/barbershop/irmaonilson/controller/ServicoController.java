package com.barbershop.irmaonilson.controller;


import com.barbershop.irmaonilson.dto.ServicoDTO;
import com.barbershop.irmaonilson.entity.Servico;
import com.barbershop.irmaonilson.service.ServicoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
public class ServicoController {

    private final ServicoService service;

    public ServicoController(ServicoService service) {
        this.service = service;
    }

    @PostMapping
    public Servico criar(@RequestBody ServicoDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<Servico> listar() {
        return service.listarAtivos();
    }

    @PutMapping("/{id}")
    public Servico atualizar(@PathVariable Long id,
                             @RequestBody ServicoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        service.remover(id);
    }
}
