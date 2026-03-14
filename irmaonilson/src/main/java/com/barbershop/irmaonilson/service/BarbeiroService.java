package com.barbershop.irmaonilson.service;


import com.barbershop.irmaonilson.dto.BarbeiroDTO;
import com.barbershop.irmaonilson.entity.Barbeiro;
import com.barbershop.irmaonilson.respository.BarbeiroRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarbeiroService {

    private final BarbeiroRepository repository;
    private final PasswordEncoder passwordEncoder;

    public BarbeiroService(BarbeiroRepository repository,
                           PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Barbeiro criar(BarbeiroDTO dto) {
        Barbeiro b = new Barbeiro();
        b.setNome(dto.getNome());
        b.setEmail(dto.getEmail());
        b.setTelefone(dto.getTelefone());
        b.setSenha(passwordEncoder.encode(dto.getSenha()));
        return repository.save(b);
    }

    public List<Barbeiro> listar() {
        return repository.findAll();
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
