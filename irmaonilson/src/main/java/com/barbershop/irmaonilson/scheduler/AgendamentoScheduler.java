package com.barbershop.irmaonilson.scheduler;


import com.barbershop.irmaonilson.respository.AgendamentoRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class AgendamentoScheduler {

    private final AgendamentoRepository repository;

    public AgendamentoScheduler(AgendamentoRepository repository) {
        this.repository = repository;
    }

    // Executa todos os dias às 00:05
    @Scheduled(cron = "0 5 0 * * ?")
    public void removerAgendamentosVencidos() {

        repository.deleteByDataBefore(LocalDate.now());

        System.out.println("Agendamentos vencidos removidos com sucesso.");
    }
}
