package com.barbershop.irmaonilson.service;


import com.barbershop.irmaonilson.dto.AgendamentoRequestDTO;
import com.barbershop.irmaonilson.entity.Agendamento;
import com.barbershop.irmaonilson.entity.Barbeiro;
import com.barbershop.irmaonilson.entity.Cliente;
import com.barbershop.irmaonilson.entity.Servico;
import com.barbershop.irmaonilson.respository.AgendamentoRepository;
import com.barbershop.irmaonilson.respository.BarbeiroRepository;
import com.barbershop.irmaonilson.respository.ClienteRepository;
import com.barbershop.irmaonilson.respository.ServicoRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;
    private final ClienteRepository clienteRepository;
    private final BarbeiroRepository barbeiroRepository;
    private final ServicoRepository servicoRepository;

    public AgendamentoService(AgendamentoRepository repository,
                              ClienteRepository clienteRepository,
                              BarbeiroRepository barbeiroRepository,
                              ServicoRepository servicoRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.barbeiroRepository = barbeiroRepository;
        this.servicoRepository = servicoRepository;
    }

    public Agendamento criar(AgendamentoRequestDTO dto) {

        // REGRA 1 — Conflito de horário
        if (repository.findByBarbeiroIdAndDataAndHorario(
                dto.getBarbeiroId(),
                dto.getData(),
                dto.getHorario()
        ).isPresent()) {
            throw new RuntimeException("Horário já ocupado para este barbeiro");
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        Barbeiro barbeiro = barbeiroRepository.findById(dto.getBarbeiroId())
                .orElseThrow(() -> new RuntimeException("Barbeiro não encontrado"));

        Servico servico = servicoRepository.findById(dto.getServicoId())
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));

        Agendamento ag = new Agendamento();
        ag.setCliente(cliente);
        ag.setBarbeiro(barbeiro);
        ag.setServico(servico);
        ag.setData(dto.getData());
        ag.setHorario(dto.getHorario());
        ag.setValor(servico.getPreco());
        ag.setCriadoEm(LocalDateTime.now());

        return repository.save(ag);
    }

    public List<Agendamento> listar() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        // Se for cliente, retorna apenas dele
        Cliente cliente = clienteRepository.findByEmail(email).orElse(null);
        if (cliente != null) {
            return repository.findByCliente(cliente);
        }

        // Se for barbeiro, retorna todos
        return repository.findAll();
    }

    public void cancelar(Long id) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Agendamento ag = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));

        Cliente cliente = clienteRepository.findByEmail(email).orElse(null);

        if (cliente != null && !ag.getCliente().getId().equals(cliente.getId())) {
            throw new RuntimeException("Você não pode cancelar esse agendamento");
        }

        // DELETE físico
        repository.deleteById(id);
    }
}
