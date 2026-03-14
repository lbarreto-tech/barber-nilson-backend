package com.barbershop.irmaonilson.controller;


import com.barbershop.irmaonilson.dto.ClienteDTO;
import com.barbershop.irmaonilson.entity.Cliente;
import com.barbershop.irmaonilson.respository.ClienteRepository;
import com.barbershop.irmaonilson.service.ClienteService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;
    private final ClienteRepository repository;

    public ClienteController(ClienteService service,
                             ClienteRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping
    public Cliente criar(@RequestBody ClienteDTO dto) {
        return service.criar(dto);
    }

    @GetMapping("/me")
    public Cliente me() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
    }
}
