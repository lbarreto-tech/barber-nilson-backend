package com.barbershop.irmaonilson.controller;


import com.barbershop.irmaonilson.dto.BarbeiroDTO;
import com.barbershop.irmaonilson.entity.Barbeiro;
import com.barbershop.irmaonilson.service.BarbeiroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barbeiros")
public class BarbeiroController {

    private final BarbeiroService service;

    public BarbeiroController(BarbeiroService service) {
        this.service = service;
    }

    @PostMapping
    public Barbeiro criar(@RequestBody BarbeiroDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<Barbeiro> listar() {
        return service.listar();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
