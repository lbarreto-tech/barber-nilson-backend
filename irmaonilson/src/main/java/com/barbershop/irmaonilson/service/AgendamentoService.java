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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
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

    // Retorna os horários DISPONÍVEIS para um barbeiro numa data específica
    public List<LocalTime> listarHorariosDisponiveis(Long barbeiroId, LocalDate data) {

        // Busca os horários já ocupados para esse barbeiro nessa data
        List<Agendamento> agendamentos = repository.findByBarbeiroIdAndData(barbeiroId, data);

        List<LocalTime> ocupados = new ArrayList<>();
        for (Agendamento ag : agendamentos) {
            ocupados.add(ag.getHorario());
        }

        // Gera todos os slots das 08:00 às 19:00 de 30 em 30 minutos
        List<LocalTime> disponiveis = new ArrayList<>();
        LocalTime inicio = LocalTime.of(8, 0);
        LocalTime fim = LocalTime.of(19, 0);

        LocalTime slot = inicio;
        while (!slot.isAfter(fim)) {
            if (!ocupados.contains(slot)) {
                disponiveis.add(slot);
            }
            slot = slot.plusMinutes(30);
        }

        return disponiveis;
    }

}
