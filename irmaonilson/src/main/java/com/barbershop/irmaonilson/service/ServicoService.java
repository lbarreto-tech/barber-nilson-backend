package com.barbershop.irmaonilson.service;


import com.barbershop.irmaonilson.dto.ServicoDTO;
import com.barbershop.irmaonilson.entity.Servico;
import com.barbershop.irmaonilson.respository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository repository;

    public ServicoService(ServicoRepository repository) {
        this.repository = repository;
    }

    public Servico criar(ServicoDTO dto) {
        Servico s = new Servico();
        s.setNome(dto.getNome());
        s.setPreco(dto.getPreco());
        s.setAtivo(true);
        return repository.save(s);
    }

    public List<Servico> listarAtivos() {
        return repository.findByAtivoTrue();
    }

    public Servico atualizar(Long id, ServicoDTO dto) {
        Servico s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));

        s.setNome(dto.getNome());
        s.setPreco(dto.getPreco());

        return repository.save(s);
    }

    public void remover(Long id) {
        Servico s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));

        s.setAtivo(false); // SOFT DELETE
        repository.save(s);
    }
}
