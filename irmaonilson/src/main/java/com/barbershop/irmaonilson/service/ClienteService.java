package com.barbershop.irmaonilson.service;


import com.barbershop.irmaonilson.dto.ClienteDTO;
import com.barbershop.irmaonilson.entity.Cliente;
import com.barbershop.irmaonilson.respository.ClienteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(ClienteRepository repository,
                          PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Cliente criar(ClienteDTO dto) {

        Cliente cliente = new Cliente();
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setTelefone(dto.getTelefone());
        cliente.setSenha(passwordEncoder.encode(dto.getSenha()));

        return repository.save(cliente);
    }
}
